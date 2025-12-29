package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.ItemRegistry;

public class Rock extends Destructible implements Lootable, Interactable {

    public Rock(int x, int y) {
        super(x, y, 6);
    }

    @Override
    public Item getLoot() {
        return new Resource(ItemRegistry.STONE, 2);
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