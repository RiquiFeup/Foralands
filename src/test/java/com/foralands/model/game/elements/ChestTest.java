package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.events.ChestOpenedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ChestTest {

    @Test
    void testChestPosition() {
        Chest chest = new Chest(4, 8);
        assertEquals(4, chest.getPosition().getX());
        assertEquals(8, chest.getPosition().getY());
    }

    @Test
    void testChestInitiallyClosed() {
        Chest chest = new Chest(0, 0);
        assertFalse(chest.isOpened());
    }

    @Test
    void testChestOpenReturnsItem() {
        Chest chest = new Chest(0, 0);
        Item item = chest.open();

        assertNotNull(item);
        assertTrue(chest.isOpened());
    }

    @Test
    void testChestOpenTwiceReturnsNull() {
        Chest chest = new Chest(0, 0);

        Item firstOpen = chest.open();
        assertNotNull(firstOpen);

        Item secondOpen = chest.open();
        assertNull(secondOpen);
    }

    @Test
    void testChestOpenedItemIsPotion() {
        Chest chest = new Chest(0, 0);
        Item item = chest.open();

        
        assertTrue(
                item.getName().equals("Health Potion") ||
                        item.getName().equals("Strength Potion"));
    }

    @Test
    void testChestObstacle() {
        Chest chest = new Chest(10, 10);
        
        assertTrue(chest.isObstacleAt(new Position(10, 11)));
        assertFalse(chest.isObstacleAt(new Position(10, 10)));
    }

    @Test
    void testInteractCollectsItemAndNotifiesQuests() {
        Chest chest = new Chest(0, 0);
        Hero hero = Mockito.mock(Hero.class);
        Inventory inventory = Mockito.mock(Inventory.class);
        QuestManager questManager = Mockito.mock(QuestManager.class);

        when(hero.getInventory()).thenReturn(inventory);
        when(hero.getQuestManager()).thenReturn(questManager);

        boolean result = chest.interact(hero);

        assertTrue(result);
        assertTrue(chest.isOpened());

        verify(inventory, times(1)).add(any(Item.class));
        verify(questManager, times(1)).notify(any(ItemCollectedEvent.class));
        verify(questManager, times(1)).notify(any(ChestOpenedEvent.class));
    }

    @Test
    void testInteractAlreadyOpened() {
        Chest chest = new Chest(0, 0);
        chest.open();

        Hero hero = Mockito.mock(Hero.class);

        boolean result = chest.interact(hero);

        assertFalse(result);
        verifyNoInteractions(hero);
    }
}
