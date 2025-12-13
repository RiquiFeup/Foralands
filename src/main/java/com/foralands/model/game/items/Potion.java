package com.foralands.model.game.items;

import com.foralands.model.game.elements.Hero;

public abstract class Potion extends Item {

    public Potion(String name) {
        super(name);
    }

    public abstract void use(Hero hero);
}