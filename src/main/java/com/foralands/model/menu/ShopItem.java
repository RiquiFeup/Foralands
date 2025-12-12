package com.foralands.model.menu;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import java.util.List;

public class ShopItem {
    private final String name;
    private final Item item;
    private final List<Resource> price;

    public ShopItem(String name, Item item, List<Resource> price) {
        this.name = name;
        this.item = item;
        this.price = price;
    }

    public String getName() { return name; }
    public Item getItem() { return item; }
    public List<Resource> getPrice() { return price; }
}