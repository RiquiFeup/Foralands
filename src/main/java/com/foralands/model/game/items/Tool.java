package com.foralands.model.game.items;

import com.foralands.model.game.elements.Destructible;

public abstract class Tool extends Equipment {
    private final int damage;

    public Tool(String name, int price, int damage) {
        super(name, price);
        this.damage = damage;
    }

    public int getDamage() { return damage; }

    public int calculateDamageAgainst(Destructible target) {
        return damage;
    }

}