package com.foralands.model.game.generation;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Rock;

public class RockGenerator extends RandomSpawningGenerator {
    public RockGenerator(int minRocks, int maxRocks) {
        super(minRocks, maxRocks);
    }

    @Override
    protected Destructible createElement(int x, int y) {
        return new Rock(x, y);
    }
}