package com.foralands.model.game.elements;

public abstract class Destructible extends Element {
    private int health;

    public Destructible(int x, int y, int health) {
        super(x, y);
        this.health = health;
    }

    public void decreaseHealth(int damage) {
        this.health -= damage;
    }

    public int getHealth() {
        return health;
    }

    public boolean isDestroyed() {
        return health <= 0;
    }

    public void increaseHealth(int amount) {
        this.health += amount;
        if (this.health > 100) this.health = 100;
    }
}