package com.foralands.model.game.elements;

import com.foralands.model.Position;

public class Portal extends Element {
    public Portal(Position position) {
        super(position.getX(), position.getY());
    }

    @Override
    public boolean isObstacleAt(Position pos) {
        return this.getPosition().getDown().equals(pos);
    }
}