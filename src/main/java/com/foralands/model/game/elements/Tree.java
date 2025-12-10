package com.foralands.model.game.elements;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;

public class Tree extends Destructible implements Lootable {

    public Tree(int x, int y) {
        super(x, y, 3);
    }

    @Override
    public Item getLoot() {
        return new Resource("Wood", 2);
    }

}
