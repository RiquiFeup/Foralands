package com.foralands.model.game.elements;

import com.foralands.model.Position;

public abstract class Element {
    private Position position;

    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean isObstacleAt(Position pos) {
        return this.position.equals(pos);
    }
}