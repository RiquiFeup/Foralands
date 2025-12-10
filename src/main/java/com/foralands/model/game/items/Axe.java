package com.foralands.model.game.items;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Tree;

public class Axe extends Tool {
    public Axe(String name, int price, int damage) {
        super(name, price, damage);
    }

    @Override
    public int calculateDamageAgainst(Destructible target) {

        if (target instanceof Tree) {
            return getDamage() * 3;
        }

        return getDamage();
    }
}