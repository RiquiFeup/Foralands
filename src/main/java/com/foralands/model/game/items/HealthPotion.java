package com.foralands.model.game.items;

import com.foralands.model.game.elements.Hero;

public class HealthPotion extends Potion {
    private final int healAmount;

    public HealthPotion() {
        super("Health Potion");
        this.healAmount = 20;
    }

    @Override
    public void use(Hero hero) {
        hero.heal(healAmount);
    }
}