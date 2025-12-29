package com.foralands.model.game.elements;

import com.foralands.model.Position;

public class Monster extends Destructible implements Interactable {
    public Monster(int x, int y, int health) {
        super(x, y, health);
    }

    @Override
    public boolean isObstacleAt(Position pos) {
        return false;
    }

    @Override
    public boolean interact(Hero hero) {
        return true;
    }
}