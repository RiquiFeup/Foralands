package com.foralands.model.menu.factory;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.menu.ShopItem;

import java.util.Arrays;
import java.util.List;

public class ShopFactory {

    public static ShopItem create(String name, Item item, Resource... costs) {
        List<Resource> priceList = Arrays.asList(costs);
        return new ShopItem(name, item, priceList);
    }
}