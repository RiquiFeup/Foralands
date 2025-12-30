package com.foralands.model.game;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.generation.WorldGenerator;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class IslandTest {

    private WorldGenerator createEmptyGenerator() {
        return Mockito.mock(WorldGenerator.class);
    }

    @Property
    void islandDimensions(@ForAll @IntRange(min = 15, max = 100) int width,
            @ForAll @IntRange(min = 15, max = 100) int height) {
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(width, height, generator);

        assertEquals(width, island.getWidth());
        assertEquals(height, island.getHeight());
    }

    @Property
    void heroStartsInsideIsland(@ForAll @IntRange(min = 12, max = 100) int width,
            @ForAll @IntRange(min = 12, max = 100) int height) {
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(width, height, generator);
        Position heroPos = island.getHero().getPosition();

        assertTrue(heroPos.getX() >= 0);
        assertTrue(heroPos.getX() < width);

        assertTrue(heroPos.getY() >= 0);
        assertTrue(heroPos.getY() < height);
    }

    @Property
    void destructiblesInsideIsland(@ForAll @IntRange(min = 20, max = 100) int width,
            @ForAll @IntRange(min = 20, max = 100) int height) {

        WorldGenerator generator = island -> {
            island.addDestructible(new Tree(Island.PADDING_X + 1, Island.PADDING_Y + 1));
            island.addDestructible(new Tree(width / 2, height / 2));
        };

        Island island = new Island(width, height, generator);

        for (Destructible d : island.getDestructibles()) {
            Position pos = d.getPosition();

            assertTrue(pos.getX() >= 0);
            assertTrue(pos.getX() < width);

            assertTrue(pos.getY() >= 0);
            assertTrue(pos.getY() < height);
        }
    }

    @Property(tries = 1000)
    void isEmpty(@ForAll @IntRange(min = 20, max = 50) int width, @ForAll @IntRange(min = 20, max = 50) int height,
            @ForAll @IntRange(min = -100, max = 100) int x, @ForAll @IntRange(min = -100, max = 100) int y) {
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(width, height, generator);
        Position pos = new Position(x, y);

        boolean insideBounds = (x >= Island.PADDING_X && x < width - Island.PADDING_X &&
                y >= Island.PADDING_Y && y < height - Island.PADDING_Y);

        boolean onDestructible = false;
        for (Destructible d : island.getDestructibles()) {
            if (d.isObstacleAt(pos)) {
                onDestructible = true;
                break;
            }
        }

        boolean onPortal = island.getBoat() != null && island.getBoat().isObstacleAt(pos);

        boolean onHero = island.getHero().getPosition().equals(pos);

        boolean expected = insideBounds && !onDestructible && !onHero && !onPortal;

        assertEquals(expected, island.isEmpty(pos));
    }

    @Test
    void testIsWalkableAtPaddingBoundary() {
        int width = 30, height = 30;
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(width, height, generator);

        assertFalse(island.isWalkable(new Position(Island.PADDING_X - 1, Island.PADDING_Y)));

        assertFalse(island.isWalkable(new Position(width - Island.PADDING_X, Island.PADDING_Y)));

        assertTrue(island.isWalkable(new Position(width / 2, height / 2)));
    }

    @Test
    void testIsWalkableBlockedByDestructible() {
        int width = 30, height = 30;
        WorldGenerator generator = island -> {

            island.addDestructible(new Tree(10, 10));
        };
        Island island = new Island(width, height, generator);

        assertFalse(island.isWalkable(new Position(10, 10)));
    }

    @Test
    void testIsWalkableBlockedByPortal() {
        int width = 30, height = 30;
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(width, height, generator);

        Position portalObstacle = island.getBoat().getPosition().getDown();
        Position headPos = portalObstacle.getUp();

        assertFalse(island.isWalkable(headPos));
    }

    @Test
    void testIsWalkableBlockedByMonster() {
        int width = 30, height = 30;
        WorldGenerator generator = island -> {
            island.addDestructible(new Monster(15, 15, 10));
        };
        Island island = new Island(width, height, generator);

        assertFalse(island.isWalkable(new Position(15, 15)));
    }

    @Test
    void testToggleQuests() {
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(30, 30, generator);

        assertTrue(island.areQuestsVisible());
        island.toggleQuests();
        assertFalse(island.areQuestsVisible());
        island.toggleQuests();
        assertTrue(island.areQuestsVisible());
    }

    @Test
    void testGetDestructible() {
        int width = 30, height = 30;
        Tree tree = new Tree(10, 10);
        WorldGenerator generator = island -> {
            island.addDestructible(tree);
        };
        Island island = new Island(width, height, generator);

        assertEquals(tree, island.getDestructible(new Position(10, 10)));
        assertNull(island.getDestructible(new Position(20, 20)));
    }

    @Test
    void testRemoveDestructible() {
        int width = 30, height = 30;
        Tree tree = new Tree(10, 10);
        WorldGenerator generator = island -> {
            island.addDestructible(tree);
        };
        Island island = new Island(width, height, generator);

        assertEquals(1, island.getDestructibles().size());
        island.removeDestructible(tree);
        assertEquals(0, island.getDestructibles().size());
    }

    @Test
    void testEvolve() {
        int width = 30, height = 30;
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(width, height, generator);

        WorldGenerator newGenerator = Mockito.mock(WorldGenerator.class);
        island.evolve(newGenerator);

        Mockito.verify(newGenerator).generate(island);
    }

    @Test
    void testConstructorWithExistingHero() {
        WorldGenerator generator = createEmptyGenerator();
        Hero existingHero = new Hero(5, 5);
        Island island = new Island(30, 30, generator, existingHero);

        assertEquals(existingHero, island.getHero());
        assertEquals(5, island.getHero().getPosition().getX());
        assertEquals(5, island.getHero().getPosition().getY());
    }

    @Test
    void testIsEmptyAtBoundary() {
        WorldGenerator generator = createEmptyGenerator();
        Island island = new Island(30, 30, generator);

        assertFalse(island.isEmpty(new Position(Island.PADDING_X - 1, 15)));
        assertFalse(island.isEmpty(new Position(30 - Island.PADDING_X, 15)));
        assertFalse(island.isEmpty(new Position(15, Island.PADDING_Y - 1)));
        assertFalse(island.isEmpty(new Position(15, 30 - Island.PADDING_Y)));

        assertTrue(island.isEmpty(new Position(Island.PADDING_X, Island.PADDING_Y + 1)));
    }
}
