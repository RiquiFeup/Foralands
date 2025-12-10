package com.foralands.model.game.items.factory;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import java.util.List;

public interface ItemGenerator {
    Item generate();
    List<Resource> getRecipe();
    String getName();
}