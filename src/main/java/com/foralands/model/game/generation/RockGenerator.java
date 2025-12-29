package com.foralands.model.game.generation;

import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Rock;
import com.foralands.model.Position;

public class RockGenerator implements WorldGenerator {
    private final int minRocks;
    private final int maxRocks;

    public RockGenerator(int minRocks, int maxRocks) {
        this.minRocks = minRocks;
        this.maxRocks = maxRocks;
    }

    @Override
    public void generate(Island island) {
        int count = (int) (Math.random() * (maxRocks - minRocks + 1)) + minRocks;

        for (int i = 0; i < count; i++) {
            int attempts = 0;
            while (attempts < 20) {
                int x = (int) (Math.random() * (island.getWidth() - 2 * Island.PADDING_X)) + Island.PADDING_X;
                int y = (int) (Math.random() * (island.getHeight() - 2 * Island.PADDING_Y)) + Island.PADDING_Y;

                Position pos = new Position(x, y);

                if (island.isWalkable(pos) && island.getDestructible(pos) == null) {
                    island.addDestructible(new Rock(x, y));
                    break;
                }
                attempts++;
            }
        }
    }
}