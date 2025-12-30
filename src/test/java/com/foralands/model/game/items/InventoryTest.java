package com.foralands.model.game.items;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory(5);
    }

    @Test
    void testAddItem() {
        Sword sword = new Sword("Wooden Sword", 5);
        inventory.add(sword);

        assertTrue(inventory.hasItem("Wooden Sword"));
    }

    @Test
    void testAddResourceStacks() {
        Resource wood1 = new Resource("Wood", 3);
        Resource wood2 = new Resource("Wood", 2);

        inventory.add(wood1);
        inventory.add(wood2);

        // Resources with same name should stack
        assertEquals(5, inventory.ResourceQuantity("Wood"));
    }

    @Test
    void testAddRespectsCapacity() {
        for (int i = 0; i < 10; i++) {
            inventory.add(new Sword("Sword" + i, i));
        }

        // Only 5 items should be added (capacity)
        assertEquals(5, inventory.getAllItems().size());
    }

    @Test
    void testHasItem() {
        Sword sword = new Sword("Wooden Sword", 5);

        assertFalse(inventory.hasItem("Wooden Sword"));
        inventory.add(sword);
        assertTrue(inventory.hasItem("Wooden Sword"));
    }

    @Test
    void testGetItem() {
        Sword sword = new Sword("Wooden Sword", 5);
        inventory.add(sword);

        assertEquals(sword, inventory.getItem("Wooden Sword"));
        assertNull(inventory.getItem("Nonexistent"));
    }

    @Test
    void testRemoveNonResourceItem() {
        Sword sword = new Sword("Wooden Sword", 5);
        inventory.add(sword);

        assertTrue(inventory.hasItem("Wooden Sword"));
        inventory.removeItem("Wooden Sword", 1);
        assertFalse(inventory.hasItem("Wooden Sword"));
    }

    @Test
    void testRemoveResourceDecreasesQuantity() {
        Resource wood = new Resource("Wood", 5);
        inventory.add(wood);

        inventory.removeItem("Wood", 2);
        assertEquals(3, inventory.ResourceQuantity("Wood"));
    }

    @Test
    void testRemoveResourceRemovesWhenQuantityZero() {
        Resource wood = new Resource("Wood", 3);
        inventory.add(wood);

        inventory.removeItem("Wood", 3);
        assertFalse(inventory.hasItem("Wood"));
    }

    @Test
    void testGetAllItems() {
        Sword sword = new Sword("Wooden Sword", 5);
        Axe axe = new Axe("Wooden Axe", 4);

        inventory.add(sword);
        inventory.add(axe);

        List<Item> items = inventory.getAllItems();
        assertEquals(2, items.size());
    }

    @Test
    void testHasResourcesTrue() {
        inventory.add(new Resource("Wood", 5));
        inventory.add(new Resource("Stone", 3));

        List<Resource> recipe = Arrays.asList(
                new Resource("Wood", 2),
                new Resource("Stone", 2));

        assertTrue(inventory.hasResources(recipe));
    }

    @Test
    void testHasResourcesFalse() {
        inventory.add(new Resource("Wood", 1));

        List<Resource> recipe = Arrays.asList(
                new Resource("Wood", 5));

        assertFalse(inventory.hasResources(recipe));
    }

    @Test
    void testResourceQuantity() {
        inventory.add(new Resource("Wood", 7));

        assertEquals(7, inventory.ResourceQuantity("Wood"));
        assertEquals(0, inventory.ResourceQuantity("Stone"));
    }

    @Test
    void testRemoveRecipeItems() {
        inventory.add(new Resource("Wood", 5));
        inventory.add(new Resource("Stone", 4));

        List<Resource> recipe = Arrays.asList(
                new Resource("Wood", 2),
                new Resource("Stone", 1));

        inventory.removeRecipeItems(recipe);

        assertEquals(3, inventory.ResourceQuantity("Wood"));
        assertEquals(3, inventory.ResourceQuantity("Stone"));
    }
}
