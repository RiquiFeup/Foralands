package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Element;

public class Hero extends Element {
    private Direction direction;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public Hero(int x, int y) {
        super(x, y);
        this.direction = Direction.UP;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }
}
