package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.ItemRegistry;

public class Tree extends Destructible implements Lootable, Interactable {

    public Tree(int x, int y) {
        super(x, y, 3);
    }

    @Override
    public Item getLoot() {
        return new Resource(ItemRegistry.WOOD, 2);
    }

    @Override
    public boolean isObstacleAt(Position pos) {
        return this.getPosition().getDown().equals(pos);
    }

    @Override
    public boolean interact(Hero hero) {
        return true;
    }
}