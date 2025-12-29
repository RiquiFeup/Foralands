package com.foralands.model.game.generation;

import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Destructible;

public abstract class RandomSpawningGenerator implements WorldGenerator {
    private final int minCount;
    private final int maxCount;

    public RandomSpawningGenerator(int minCount, int maxCount) {
        this.minCount = minCount;
        this.maxCount = maxCount;
    }

    @Override
    public void generate(Island island) {
        int count = (int) (Math.random() * (maxCount - minCount + 1)) + minCount;

        for (int i = 0; i < count; i++) {
            int attempts = 0;
            while (attempts < 20) {
                int x = (int) (Math.random() * (island.getWidth() - 2 * Island.PADDING_X)) + Island.PADDING_X;
                int y = (int) (Math.random() * (island.getHeight() - 2 * Island.PADDING_Y)) + Island.PADDING_Y;

                Position pos = new Position(x, y);

                if (island.isWalkable(pos) && island.isEmpty(pos)) {
                    island.addDestructible(createElement(x, y));
                    break;
                }
                attempts++;
            }
        }
    }

    protected abstract Destructible createElement(int x, int y);
}