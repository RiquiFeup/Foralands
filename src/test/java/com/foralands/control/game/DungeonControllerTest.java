package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Portal;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Sword;
import com.foralands.model.game.quests.QuestManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DungeonControllerTest {

    private DungeonController controller;
    private Dungeon dungeon;
    private Hero hero;
    private Game game;
    private Inventory inventory;
    private QuestManager questManager;
    private Portal portal;

    @BeforeEach
    public void setUp() {
        dungeon = Mockito.mock(Dungeon.class);
        hero = Mockito.mock(Hero.class);
        game = Mockito.mock(Game.class);
        inventory = Mockito.mock(Inventory.class);
        questManager = Mockito.mock(QuestManager.class);
        portal = Mockito.mock(Portal.class);

        when(dungeon.getHero()).thenReturn(hero);
        when(hero.getInventory()).thenReturn(inventory);
        when(hero.getQuestManager()).thenReturn(questManager);
        when(hero.getHealth()).thenReturn(100);
        when(dungeon.getBoat()).thenReturn(portal);
        when(portal.getPosition()).thenReturn(new Position(100, 100));
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>());
        when(dungeon.getChests()).thenReturn(new ArrayList<>());
        when(questManager.getQuests()).thenReturn(new ArrayList<>());

        controller = new DungeonController(dungeon);
    }

    @Test
    public void testMoveUp() throws IOException {
        Position currentPos = new Position(5, 5);
        Position nextPos = currentPos.getUp();

        when(hero.getPosition()).thenReturn(currentPos);
        when(dungeon.isWalkable(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.UP, 0);

        verify(hero, times(1)).setPosition(nextPos);
        verify(hero, times(1)).setDirection(Hero.Direction.UP);
    }

    @Test
    public void testMoveDown() throws IOException {
        Position currentPos = new Position(5, 5);
        Position nextPos = currentPos.getDown();

        when(hero.getPosition()).thenReturn(currentPos);
        when(dungeon.isWalkable(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.DOWN, 0);

        verify(hero, times(1)).setPosition(nextPos);
        verify(hero, times(1)).setDirection(Hero.Direction.DOWN);
    }

    @Test
    public void testMoveLeft() throws IOException {
        Position currentPos = new Position(5, 5);
        Position nextPos = currentPos.getLeft();

        when(hero.getPosition()).thenReturn(currentPos);
        when(dungeon.isWalkable(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.LEFT, 0);

        verify(hero, times(1)).setPosition(nextPos);
        verify(hero, times(1)).setDirection(Hero.Direction.LEFT);
    }

    @Test
    public void testMoveRight() throws IOException {
        Position currentPos = new Position(5, 5);
        Position nextPos = currentPos.getRight();

        when(hero.getPosition()).thenReturn(currentPos);
        when(dungeon.isWalkable(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.RIGHT, 0);

        verify(hero, times(1)).setPosition(nextPos);
        verify(hero, times(1)).setDirection(Hero.Direction.RIGHT);
    }

    @Test
    public void testMoveBlocked() throws IOException {
        Position currentPos = new Position(5, 5);
        Position nextPos = currentPos.getUp();

        when(hero.getPosition()).thenReturn(currentPos);
        when(dungeon.isWalkable(nextPos)).thenReturn(false);

        controller.step(game, GUI.ACTION.UP, 0);

        verify(hero, never()).setPosition(any());
        verify(hero, times(1)).setDirection(Hero.Direction.UP);
    }

    @Test
    public void testAttackMonster() throws IOException {
        Position heroPos = new Position(5, 5);

        Monster monster = Mockito.mock(Monster.class);
        when(monster.getPosition()).thenReturn(new Position(5, 4));
        when(monster.getHealth()).thenReturn(10);
        when(monster.isDestroyed()).thenReturn(false);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.getDamage(any())).thenReturn(5);

        when(dungeon.getMonsterAt(any())).thenReturn(monster);
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>(List.of(monster)));
        when(dungeon.getChests()).thenReturn(new ArrayList<>());
        when(dungeon.isWalkable(any())).thenReturn(false);

        controller.step(game, GUI.ACTION.ATTACK, 0);

        verify(hero, times(1)).triggerAttack();
        verify(monster, times(1)).decreaseHealth(5);
    }

    @Test
    public void testAttackKillsMonster() throws IOException {
        Position heroPos = new Position(5, 5);

        Monster monster = Mockito.mock(Monster.class);
        when(monster.getPosition()).thenReturn(new Position(5, 4));
        when(monster.getHealth()).thenReturn(0);
        when(monster.isDestroyed()).thenReturn(true);

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.getDamage(any())).thenReturn(10);

        when(dungeon.getMonsterAt(any())).thenReturn(monster);
        when(dungeon.getMonsters()).thenReturn(monsters);
        when(dungeon.getChests()).thenReturn(new ArrayList<>());
        when(dungeon.isWalkable(any())).thenReturn(false);

        controller.step(game, GUI.ACTION.ATTACK, 0);

        verify(dungeon, times(1)).removeMonster(monster);
    }

    @Test
    public void testAttackOpenChestWhenNoMonsters() throws IOException {
        Position heroPos = new Position(5, 5);

        Chest chest = Mockito.mock(Chest.class);

        when(chest.getPosition()).thenReturn(new Position(5, 4));
        when(chest.isOpened()).thenReturn(false);
        when(chest.interact(hero)).thenReturn(true);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);

        when(dungeon.getMonsterAt(any())).thenReturn(null);
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>());
        when(dungeon.getChests()).thenReturn(List.of(chest));

        when(questManager.isQuestCompleted("Dungeon Cleared")).thenReturn(true);

        controller.step(game, GUI.ACTION.ATTACK, 0);

        verify(chest, times(1)).interact(hero);
        verify(dungeon, times(1)).removeChest(chest);
    }

    @Test
    public void testChestInteractionBlockedWhenMonstersExist() throws IOException {
        Position heroPos = new Position(5, 5);

        Chest chest = Mockito.mock(Chest.class);
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(7, 7));
        when(monster.getHealth()).thenReturn(10);

        when(chest.getPosition()).thenReturn(new Position(5, 4));
        when(chest.isOpened()).thenReturn(false);
        when(chest.interact(hero)).thenReturn(true);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);

        when(dungeon.getMonsterAt(any())).thenReturn(null);
        when(dungeon.getMonsters()).thenReturn(List.of(monster));
        when(dungeon.getChests()).thenReturn(List.of(chest));
        when(dungeon.isWalkable(any())).thenReturn(false);

        when(questManager.isQuestCompleted("Dungeon Cleared")).thenReturn(false);

        controller.step(game, GUI.ACTION.ATTACK, 0);

        verify(chest, never()).interact(hero);
    }

    @Test
    public void testQuitOpensPauseMenu() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(any());
    }

    @Test
    public void testBackToIslandWhenNextToPortalAndQuestsCompleted() throws IOException {
        Position heroPos = new Position(5, 5);
        Position portalPos = new Position(5, 4);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(portal.getPosition()).thenReturn(portalPos);
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>());
        when(dungeon.getMonsterAt(any())).thenReturn(null);

        when(questManager.isQuestCompleted("Dungeon Cleared")).thenReturn(true);
        when(questManager.isQuestCompleted("Treasure Hunter")).thenReturn(true);

        controller.step(game, GUI.ACTION.ATTACK, 0);

        verify(game, times(1)).setState(any());
    }

    @Test
    public void testSelectTriggersPortalReturn() throws IOException {
        Position heroPos = new Position(5, 5);
        Position portalPos = new Position(5, 4);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(portal.getPosition()).thenReturn(portalPos);
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>());
        when(dungeon.getMonsterAt(any())).thenReturn(null);

        when(questManager.isQuestCompleted("Dungeon Cleared")).thenReturn(true);
        when(questManager.isQuestCompleted("Treasure Hunter")).thenReturn(true);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(any());
    }

    @Test
    public void testAttackTargetBelowWhenFrontEmpty() throws IOException {
        Position heroPos = new Position(5, 5);
        Monster monster = Mockito.mock(Monster.class);

        when(hero.getPosition()).thenReturn(heroPos);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.getDamage(any())).thenReturn(5);

        when(dungeon.getMonsterAt(new Position(5, 4))).thenReturn(null);
        when(dungeon.getMonsterAt(new Position(5, 5))).thenReturn(monster);
        when(monster.getPosition()).thenReturn(new Position(5, 5));
        when(monster.getHealth()).thenReturn(10);
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>(List.of(monster)));

        controller.step(game, GUI.ACTION.ATTACK, 0);

        verify(monster, times(1)).decreaseHealth(5);
    }
}
