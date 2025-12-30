package com.foralands.model.game.generation;

import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Tree;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

public class TreeGeneratorTest {

    private final WorldGenerator emptyGenerator = island -> {
    };

    @Test
    public void testTreeGeneratorCreatesTreesInRange() {
        Island island = new Island(30, 20, emptyGenerator);
        TreeGenerator generator = new TreeGenerator(5, 10);

        generator.generate(island);

        int treeCount = island.getDestructibles().size();
        assertTrue(treeCount >= 5 && treeCount <= 10);
    }

    @Test
    public void testTreeGeneratorWithExactCount() {
        Island island = new Island(30, 20, emptyGenerator);
        TreeGenerator generator = new TreeGenerator(5, 5);

        generator.generate(island);

        assertTrue(island.getDestructibles().size() <= 5);
    }

    @Test
    public void testTreesPlacedWithinBounds() {
        Island island = new Island(30, 20, emptyGenerator);
        TreeGenerator generator = new TreeGenerator(10, 15);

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
    public void testTreesNotOverlapping() {
        Island island = new Island(30, 20, emptyGenerator);
        TreeGenerator generator = new TreeGenerator(5, 10);

        generator.generate(island);

        var destructibles = island.getDestructibles();
        for (int i = 0; i < destructibles.size(); i++) {
            for (int j = i + 1; j < destructibles.size(); j++) {
                assertNotEquals(
                        destructibles.get(i).getPosition(),
                        destructibles.get(j).getPosition());
            }
        }
    }

    @Test
    public void testTreeGeneratorGeneratesTreeType() {
        Island island = new Island(30, 20, emptyGenerator);
        TreeGenerator generator = new TreeGenerator(1, 1);

        generator.generate(island);

        if (!island.getDestructibles().isEmpty()) {
            assertTrue(island.getDestructibles().get(0) instanceof Tree);
        }
    }

    @Test
    public void testGeneratorHandlesFullIsland() {
        Island island = mock(Island.class);
        when(island.getWidth()).thenReturn(30);
        when(island.getHeight()).thenReturn(20);

        when(island.isWalkable(any())).thenReturn(false);
        when(island.isEmpty(any())).thenReturn(false);

        TreeGenerator generator = new TreeGenerator(5, 5);
        generator.generate(island);

        verify(island, never())
                .addDestructible(any());
    }
}
