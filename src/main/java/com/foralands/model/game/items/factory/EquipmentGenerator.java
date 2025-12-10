package com.foralands.model.game.items.factory;

import com.foralands.model.game.items.*;
import java.util.List;

public class EquipmentGenerator implements ItemGenerator {
    private final Equipment prototype;
    private final List<Resource> recipe;

    public EquipmentGenerator(Equipment prototype, List<Resource> recipe) {
        this.prototype = prototype;
        this.recipe = recipe;
    }

    @Override
    public Item generate() {

        if (prototype instanceof Tool) {
            Tool t = (Tool) prototype;

            if (prototype instanceof Axe)
                return new Axe(t.getName(), t.getPrice(), t.getDamage());

            if (prototype instanceof Sword)
                return new Sword(t.getName(), t.getPrice(), t.getDamage());
        }

        return null;
    }

    @Override
    public List<Resource> getRecipe() { return recipe; }

    @Override
    public String getName() { return prototype.getName(); }
}