package com.foralands.model.game.items;

import com.foralands.model.game.elements.Hero;

public class StrengthPotion extends Potion {
    private final int strengthAmount;

    public StrengthPotion() {
        super("Strength Potion");
        this.strengthAmount = 1;
    }

    @Override
    public void use(Hero hero) {
        hero.increaseStrength(strengthAmount);
    }
}