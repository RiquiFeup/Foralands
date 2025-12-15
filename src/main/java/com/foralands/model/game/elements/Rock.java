package com.foralands.model.game.elements;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;

public class Rock extends Destructible implements Lootable {

    public Rock(int x, int y) {
        super(x, y, 6);
    }

    @Override
    public Item getLoot() {
        return new Resource("Stone", 2);
    }
}