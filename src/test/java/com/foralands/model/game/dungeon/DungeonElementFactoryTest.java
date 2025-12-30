package com.foralands.model.game.dungeon;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.quests.QuestManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DungeonElementFactoryTest {

    private Dungeon dungeon;
    private Hero hero;

    @BeforeEach
    public void setUp() {
        hero = Mockito.mock(Hero.class);
        Inventory inventory = Mockito.mock(Inventory.class);
        QuestManager questManager = Mockito.mock(QuestManager.class);

        when(hero.getInventory()).thenReturn(inventory);
        when(hero.getQuestManager()).thenReturn(questManager);
        when(hero.getPosition()).thenReturn(new Position(0, 0));

        dungeon = new Dungeon(20, 15, hero);
    }

    @Test
    public void testCreateWall() {
        DungeonElementFactory.createElement('#', 5, 5, dungeon);

        assertTrue(dungeon.getBlockedTiles(new Position(5, 5)));
    }

    @Test
    public void testCreateFloor() {
        DungeonElementFactory.createElement('.', 6, 6, dungeon);

        assertTrue(dungeon.getFloorTiles(new Position(6, 6)));
    }

    @Test
    public void testCreateHeroSpawn() {
        DungeonElementFactory.createElement('H', 7, 7, dungeon);

        verify(hero, times(1)).setPosition(new Position(7, 7));
        assertTrue(dungeon.getFloorTiles(new Position(7, 7)));
    }

    @Test
    public void testCreateChest() {
        DungeonElementFactory.createElement('C', 8, 8, dungeon);

        assertEquals(1, dungeon.getChests().size());
        assertEquals(new Position(8, 8), dungeon.getChests().get(0).getPosition());
    }

    @Test
    public void testCreateMonster() {
        DungeonElementFactory.createElement('M', 9, 9, dungeon);

        assertEquals(1, dungeon.getMonsters().size());
        assertEquals(new Position(9, 9), dungeon.getMonsters().get(0).getPosition());
        assertTrue(dungeon.getFloorTiles(new Position(9, 9)));
    }

    @Test
    public void testCreatePortal() {
        DungeonElementFactory.createElement('P', 10, 10, dungeon);

        assertNotNull(dungeon.getBoat());
        assertEquals(new Position(10, 10), dungeon.getBoat().getPosition());
        assertTrue(dungeon.getFloorTiles(new Position(10, 10)));
    }

    @Test
    public void testUnknownCharacterDoesNothing() {
        int initialChestCount = dungeon.getChests().size();
        int initialMonsterCount = dungeon.getMonsters().size();

        DungeonElementFactory.createElement('X', 11, 11, dungeon);

        assertEquals(initialChestCount, dungeon.getChests().size());
        assertEquals(initialMonsterCount, dungeon.getMonsters().size());
        assertFalse(dungeon.getFloorTiles(new Position(11, 11)));
        assertFalse(dungeon.getBlockedTiles(new Position(11, 11)));
    }

    @Test
    public void testMultipleElementsCreation() {
        DungeonElementFactory.createElement('.', 1, 1, dungeon);
        DungeonElementFactory.createElement('#', 2, 1, dungeon);
        DungeonElementFactory.createElement('C', 3, 1, dungeon);
        DungeonElementFactory.createElement('M', 4, 1, dungeon);
        DungeonElementFactory.createElement('P', 5, 1, dungeon);

        assertTrue(dungeon.getFloorTiles(new Position(1, 1)));
        assertTrue(dungeon.getBlockedTiles(new Position(2, 1)));
        assertEquals(1, dungeon.getChests().size());
        assertEquals(1, dungeon.getMonsters().size());
        assertNotNull(dungeon.getBoat());
    }
}
