package com.foralands.model.game.services;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Lootable;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CombatServiceTest {

    private CombatService combatService;
    private Destructible attacker;
    private Destructible target;

    @BeforeEach
    void setUp() {
        combatService = new CombatService();
        attacker = mock(Destructible.class);
        target = mock(Destructible.class);
    }

    @Test
    void testExecuteAttack_TargetNotDestroyed() {
        when(target.isDestroyed()).thenReturn(false);

        boolean result = combatService.executeAttack(attacker, target);

        verify(target).decreaseHealth(5);
        verify(target).isDestroyed();
        assertFalse(result);
    }

    @Test
    void testExecuteAttack_TargetDestroyed_NoLoot() {
        when(target.isDestroyed()).thenReturn(true);

        boolean result = combatService.executeAttack(attacker, target);

        verify(target).decreaseHealth(5);
        assertTrue(result);
    }

    @Test
    void testCalculateDamage_HeroAttacker() {
        Hero hero = mock(Hero.class);
        when(hero.getDamage(target)).thenReturn(10);
        when(target.isDestroyed()).thenReturn(false);

        combatService.executeAttack(hero, target);

        verify(hero).getDamage(target);
        verify(target).decreaseHealth(10);
    }

    @Test
    void testHandleDeath_HeroLootable_WithLoot() {
        Hero hero = mock(Hero.class);
        Inventory inventory = mock(Inventory.class);
        QuestManager questManager = mock(QuestManager.class);
        when(hero.getInventory()).thenReturn(inventory);
        when(hero.getQuestManager()).thenReturn(questManager);

        Destructible lootableTarget = mock(Destructible.class, withSettings().extraInterfaces(Lootable.class));
        Item loot = mock(Item.class);
        when(loot.getName()).thenReturn("Gold");
        when(((Lootable) lootableTarget).getLoot()).thenReturn(loot);
        when(lootableTarget.isDestroyed()).thenReturn(true);
        when(hero.getDamage(lootableTarget)).thenReturn(10);

        combatService.executeAttack(hero, lootableTarget);

        verify(inventory).add(loot);
        verify(questManager).notify(any(ItemCollectedEvent.class));
    }

    @Test
    void testHandleDeath_HeroLootable_NullLoot() {
        Hero hero = mock(Hero.class);

        Destructible lootableTarget = mock(Destructible.class, withSettings().extraInterfaces(Lootable.class));
        when(((Lootable) lootableTarget).getLoot()).thenReturn(null);
        when(lootableTarget.isDestroyed()).thenReturn(true);
        when(hero.getDamage(lootableTarget)).thenReturn(10);

        combatService.executeAttack(hero, lootableTarget);

        Inventory inventory = mock(Inventory.class);
        when(hero.getInventory()).thenReturn(inventory);

        verify(inventory, never()).add(any());
    }

    @Test
    void testHandleDeath_NotHero_Lootable() {
        Destructible monsterAttacker = mock(Monster.class);
        Destructible lootableTarget = mock(Destructible.class, withSettings().extraInterfaces(Lootable.class));
        when(lootableTarget.isDestroyed()).thenReturn(true);

        combatService.executeAttack(monsterAttacker, lootableTarget);

        verify((Lootable) lootableTarget, never()).getLoot();
    }
}
