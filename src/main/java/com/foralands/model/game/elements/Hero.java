package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Element;

public class Hero extends Element {
    public Hero(int x, int y) {
        super(x, y);
    }

    public Position moveLeft() {
        return getPosition().getLeft();
    }

    public Position moveRight() {
        return getPosition().getRight();
    }

    public Position moveUp() {
        return getPosition().getUp();
    }

    public Position moveDown() {
        return getPosition().getDown();
    }

}
