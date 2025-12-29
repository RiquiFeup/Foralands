package com.foralands.model.game.generation;

import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.Position;

public class TreeGenerator implements WorldGenerator {
    private final int minTrees;
    private final int maxTrees;

    public TreeGenerator(int minTrees, int maxTrees) {
        this.minTrees = minTrees;
        this.maxTrees = maxTrees;
    }

    @Override
    public void generate(Island island) {
        int count = (int) (Math.random() * (maxTrees - minTrees + 1)) + minTrees;

        for (int i = 0; i < count; i++) {
            int attempts = 0;
            while (attempts < 20) {
                int x = (int) (Math.random() * (island.getWidth() - 2 * Island.PADDING_X)) + Island.PADDING_X;
                int y = (int) (Math.random() * (island.getHeight() - 2 * Island.PADDING_Y)) + Island.PADDING_Y;

                if (island.isWalkable(new Position(x, y))) {
                    island.addDestructible(new Tree(x, y));
                    break;
                }
                attempts++;
            }
        }
    }
}