package com.foralands.model.game.dungeon;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Boat;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.quests.QuestManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DungeonTest {

    private Dungeon dungeon;
    private Hero hero;
    private Inventory inventory;
    private QuestManager questManager;

    @BeforeEach
    public void setUp() {
        hero = Mockito.mock(Hero.class);
        inventory = Mockito.mock(Inventory.class);
        questManager = Mockito.mock(QuestManager.class);

        when(hero.getInventory()).thenReturn(inventory);
        when(hero.getQuestManager()).thenReturn(questManager);
        when(hero.getPosition()).thenReturn(new Position(5, 5));

        dungeon = new Dungeon(20, 15, hero);
    }

    @Test
    public void testDungeonDimensions() {
        assertEquals(20, dungeon.getWidth());
        assertEquals(15, dungeon.getHeight());
    }

    @Test
    public void testGetHero() {
        assertEquals(hero, dungeon.getHero());
    }

    @Test
    public void testAddFloorTile() {
        dungeon.addFloor(5, 5);
        assertTrue(dungeon.getFloorTiles(new Position(5, 5)));
    }

    @Test
    public void testAddWallTile() {
        dungeon.addWall(3, 3);
        assertTrue(dungeon.getBlockedTiles(new Position(3, 3)));
    }

    @Test
    public void testAddAndGetBoat() {
        Boat boat = Mockito.mock(Boat.class);
        when(boat.getPosition()).thenReturn(new Position(1, 1));

        dungeon.addBoat(boat);

        assertEquals(boat, dungeon.getBoat());
    }

    @Test
    public void testAddAndGetChests() {
        Chest chest1 = Mockito.mock(Chest.class);
        Chest chest2 = Mockito.mock(Chest.class);
        when(chest1.getPosition()).thenReturn(new Position(2, 2));
        when(chest2.getPosition()).thenReturn(new Position(3, 3));

        dungeon.addChest(chest1);
        dungeon.addChest(chest2);

        assertEquals(2, dungeon.getChests().size());
        assertTrue(dungeon.getChests().contains(chest1));
        assertTrue(dungeon.getChests().contains(chest2));
    }

    @Test
    public void testAddAndGetMonsters() {
        Monster monster1 = Mockito.mock(Monster.class);
        Monster monster2 = Mockito.mock(Monster.class);

        dungeon.addMonster(monster1);
        dungeon.addMonster(monster2);

        assertEquals(2, dungeon.getMonsters().size());
    }

    @Test
    public void testRemoveMonster() {
        Monster monster = Mockito.mock(Monster.class);

        dungeon.addMonster(monster);
        assertEquals(1, dungeon.getMonsters().size());

        dungeon.removeMonster(monster);
        assertEquals(0, dungeon.getMonsters().size());
    }

    @Test
    public void testIsMonsterAt() {
        Monster monster = Mockito.mock(Monster.class);
        Position monsterPos = new Position(7, 7);
        when(monster.getPosition()).thenReturn(monsterPos);

        dungeon.addMonster(monster);

        assertTrue(dungeon.isMonsterAt(monsterPos));
        assertFalse(dungeon.isMonsterAt(new Position(8, 8)));
    }

    @Test
    public void testGetMonsterAt() {
        Monster monster = Mockito.mock(Monster.class);
        Position monsterPos = new Position(7, 7);
        when(monster.getPosition()).thenReturn(monsterPos);

        dungeon.addMonster(monster);

        assertEquals(monster, dungeon.getMonsterAt(monsterPos));
        assertNull(dungeon.getMonsterAt(new Position(8, 8)));
    }

    @Test
    public void testIsEmptyOnFloorTile() {
        Boat boat = Mockito.mock(Boat.class);
        when(boat.getPosition()).thenReturn(new Position(0, 0));
        dungeon.addBoat(boat);

        dungeon.addFloor(10, 10);
        assertTrue(dungeon.isEmpty(new Position(10, 10)));
    }

    @Test
    public void testIsEmptyOutOfBounds() {
        assertFalse(dungeon.isEmpty(new Position(-1, 0)));
        assertFalse(dungeon.isEmpty(new Position(0, -1)));
        assertFalse(dungeon.isEmpty(new Position(20, 0)));
        assertFalse(dungeon.isEmpty(new Position(0, 15)));
    }

    @Test
    public void testIsEmptyOnWall() {
        Boat boat = Mockito.mock(Boat.class);
        when(boat.getPosition()).thenReturn(new Position(0, 0));
        dungeon.addBoat(boat);

        dungeon.addFloor(5, 5);
        dungeon.addWall(5, 5);

        assertFalse(dungeon.isEmpty(new Position(5, 5)));
    }

    @Test
    public void testIsEmptyOnChest() {
        Boat boat = Mockito.mock(Boat.class);
        when(boat.getPosition()).thenReturn(new Position(0, 0));
        dungeon.addBoat(boat);

        Chest chest = Mockito.mock(Chest.class);
        Position chestPos = new Position(6, 6);
        when(chest.getPosition()).thenReturn(chestPos);

        dungeon.addFloor(6, 6);
        dungeon.addChest(chest);

        assertFalse(dungeon.isEmpty(chestPos));
    }

    @Test
    public void testIsEmptyOnBoat() {
        Boat boat = Mockito.mock(Boat.class);
        Position boatPos = new Position(1, 1);
        when(boat.getPosition()).thenReturn(boatPos);
        dungeon.addBoat(boat);

        dungeon.addFloor(1, 1);

        assertFalse(dungeon.isEmpty(boatPos));
    }

    @Test
    public void testToggleQuests() {
        assertTrue(dungeon.areQuestsVisible());
        dungeon.toggleQuests();
        assertFalse(dungeon.areQuestsVisible());
        dungeon.toggleQuests();
        assertTrue(dungeon.areQuestsVisible());
    }

    @Test
    public void testSetHeroSpawn() {
        dungeon.setHeroSpawn(8, 8);

        verify(hero, times(1)).setPosition(new Position(8, 8));
    }
}
