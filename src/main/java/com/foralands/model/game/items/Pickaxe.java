package com.foralands.model.game.items;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Rock;

public class Pickaxe extends Tool{
    public Pickaxe(String name, int damage) {
        super(name, damage);
    }

    @Override
    public int calculateDamageAgainst(Destructible target) {

        if (target instanceof Rock) {
            return getDamage() * 3;
        }

        return getDamage();
    }
}
