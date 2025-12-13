package com.foralands.model.game.generation;

import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Rock;
import com.foralands.model.Position;

public class RockGenerator implements WorldGenerator {
    private final int quantity;

    public RockGenerator(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public void generate(Island island) {
        for (int i = 0; i < quantity; i++) {
            int x = (int) (Math.random() * (island.getWidth() - 2 * Island.PADDING_X)) + Island.PADDING_X;
            int y = (int) (Math.random() * (island.getHeight() - 2 * Island.PADDING_Y)) + Island.PADDING_Y;

            if (island.isEmpty(new Position(x, y))) {
                island.addDestructible(new Rock(x, y));
            }
        }
    }
}