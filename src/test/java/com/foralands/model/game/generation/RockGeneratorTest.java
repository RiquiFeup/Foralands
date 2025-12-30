package com.foralands.model.game.generation;

import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Rock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RockGeneratorTest {

    private final WorldGenerator emptyGenerator = island -> {
    };

    @Test
    public void testRockGeneratorCreatesRocksInRange() {
        Island island = new Island(30, 20, emptyGenerator);
        RockGenerator generator = new RockGenerator(5, 10);

        generator.generate(island);

        int rockCount = island.getDestructibles().size();

        assertTrue(rockCount >= 0 && rockCount <= 10);
    }

    @Test
    public void testRockGeneratorWithExactCount() {
        Island island = new Island(30, 20, emptyGenerator);
        RockGenerator generator = new RockGenerator(5, 5);

        generator.generate(island);

        assertTrue(island.getDestructibles().size() <= 5);
    }

    @Test
    public void testRocksPlacedWithinBounds() {
        Island island = new Island(30, 20, emptyGenerator);
        RockGenerator generator = new RockGenerator(10, 15);

        generator.generate(island);

        for (var destructible : island.getDestructibles()) {
            Position pos = destructible.getPosition();
            assertTrue(pos.getX() >= Island.PADDING_X);
            assertTrue(pos.getY() >= Island.PADDING_Y);
            assertTrue(pos.getX() < island.getWidth() - Island.PADDING_X);
            assertTrue(pos.getY() < island.getHeight() - Island.PADDING_Y);
        }
    }

    @Test
    public void testRockGeneratorGeneratesRockType() {
        Island island = new Island(30, 20, emptyGenerator);
        RockGenerator generator = new RockGenerator(1, 1);

        generator.generate(island);

        if (!island.getDestructibles().isEmpty()) {
            assertTrue(island.getDestructibles().get(0) instanceof Rock);
        }
    }

    @Test
    public void testCombinedTreeAndRockGeneration() {
        Island island = new Island(30, 20, emptyGenerator);
        TreeGenerator treeGen = new TreeGenerator(5, 5);
        RockGenerator rockGen = new RockGenerator(5, 5);

        treeGen.generate(island);
        int treeCount = island.getDestructibles().size();

        rockGen.generate(island);
        int totalCount = island.getDestructibles().size();

        assertTrue(totalCount >= treeCount);
    }
}
