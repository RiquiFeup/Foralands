package com.foralands.model.menu;

import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.Sword;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ShopItemTest {

    @Test
    public void testShopItemConstruction() {
        Sword sword = new Sword("Test Sword", 5);
        List<Resource> price = Arrays.asList(new Resource("Wood", 10));

        ShopItem shopItem = new ShopItem("Test Item", sword, price);

        assertEquals("Test Item", shopItem.getName());
        assertEquals(sword, shopItem.getItem());
        assertEquals(price, shopItem.getPrice());
    }

    @Test
    public void testGetName() {
        Sword sword = new Sword("Test Sword", 5);
        List<Resource> price = Arrays.asList(new Resource("Wood", 10));

        ShopItem shopItem = new ShopItem("My Item", sword, price);

        assertEquals("My Item", shopItem.getName());
    }

    @Test
    public void testGetItem() {
        Sword sword = new Sword("Test Sword", 5);
        List<Resource> price = Arrays.asList(new Resource("Wood", 10));

        ShopItem shopItem = new ShopItem("Item", sword, price);

        assertEquals(sword, shopItem.getItem());
        assertEquals("Test Sword", shopItem.getItem().getName());
    }

    @Test
    public void testGetPriceWithMultipleResources() {
        Sword sword = new Sword("Test Sword", 5);
        List<Resource> price = Arrays.asList(
                new Resource("Wood", 10),
                new Resource("Stone", 5));

        ShopItem shopItem = new ShopItem("Item", sword, price);

        assertEquals(2, shopItem.getPrice().size());
        assertEquals("Wood", shopItem.getPrice().get(0).getName());
        assertEquals("Stone", shopItem.getPrice().get(1).getName());
    }
}
