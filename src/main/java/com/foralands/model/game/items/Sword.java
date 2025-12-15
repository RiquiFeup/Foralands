package com.foralands.model.game.items;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Tree;

public class Sword extends Tool {
    public Sword(String name, int damage) {
        super(name, damage);
    }

    @Override
    public int calculateDamageAgainst(Destructible target) {

        if (target instanceof Monster) {
            return getDamage() * 3;
        }

        return getDamage();
    }
}