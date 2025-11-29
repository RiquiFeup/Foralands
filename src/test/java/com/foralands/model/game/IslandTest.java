package com.foralands.model.game;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Tree;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;

import static org.junit.jupiter.api.Assertions.*;

public class IslandTest {

    @Property
    void islandDimensions(@ForAll @IntRange(min = 15, max = 100) int width, @ForAll @IntRange(min = 15, max = 100) int height) {

        Island island = new Island(width, height);

        assertEquals(width, island.getWidth());
        assertEquals(height, island.getHeight());
    }

    @Property
    void heroStartsInsideIsland(@ForAll @IntRange(min = 12, max = 100) int width, @ForAll @IntRange(min = 12, max = 100) int height) {

        Island island = new Island(width, height);
        Position heroPos = island.getHero().getPosition();

        assertTrue(heroPos.getX() >= 0);
        assertTrue(heroPos.getX() < width);

        assertTrue(heroPos.getY() >= 0);
        assertTrue(heroPos.getY() < height);
    }

    @Property
    void treesInsideIsland(@ForAll @IntRange(min = 20, max = 100) int width, @ForAll @IntRange(min = 20, max = 100) int height) {

        Island island = new Island(width, height);

        for (Tree tree : island.getTrees()) {
            Position pos = tree.getPosition();

            assertTrue(pos.getX() >= 0);
            assertTrue(pos.getX() < width);

            assertTrue(pos.getY() >= 0);
            assertTrue(pos.getY() < height);
        }
    }

    @Property(tries = 10000)
    void isEmpty(@ForAll @IntRange(min = 20, max = 50) int width, @ForAll @IntRange(min = 20, max = 50) int height, @ForAll @IntRange(min = -1_000, max = 1_000) int x, @ForAll @IntRange(min = -1_000, max = 1_000) int y) {

        Island island = new Island(width, height);
        Position pos = new Position(x, y);

        boolean insideBounds = (x >= 0 && x < width && y >= 0 && y < height);

        boolean insideTree = false;
        for (Tree t : island.getTrees()) {
            if (t.getPosition().equals(pos)) {
                insideTree = true;
                break;
            }
        }

        boolean expected = insideBounds && !insideTree;

        assertEquals(expected, island.isEmpty(pos));
    }
}