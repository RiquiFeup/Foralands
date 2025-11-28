package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Element;

public class Hero extends Element {
    public Hero(int x, int y) {
        super(x, y);
    }

    public Position moveLeft() {
        return new Position(getPosition().getX(), getPosition().getY()).getLeft();
    }

    public Position moveRight() {
        return new Position(getPosition().getX(), getPosition().getY()).getRight();
    }

    public Position moveUp() {
        return new Position(getPosition().getX(), getPosition().getY()).getUp();
    }

    public Position moveDown() {
        return new Position(getPosition().getX(), getPosition().getY()).getDown();
    }

}
