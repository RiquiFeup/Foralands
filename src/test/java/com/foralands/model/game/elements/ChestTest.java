package com.foralands.model.game.elements;

import com.foralands.model.game.items.Item;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChestTest {

    @Test
    void testChestPosition() {
        Chest chest = new Chest(4, 8);
        assertEquals(4, chest.getPosition().getX());
        assertEquals(8, chest.getPosition().getY());
    }

    @Test
    void testChestInitiallyClosed() {
        Chest chest = new Chest(0, 0);
        assertFalse(chest.isOpened());
    }

    @Test
    void testChestOpenReturnsItem() {
        Chest chest = new Chest(0, 0);
        Item item = chest.open();

        assertNotNull(item);
        assertTrue(chest.isOpened());
    }

    @Test
    void testChestOpenTwiceReturnsNull() {
        Chest chest = new Chest(0, 0);

        Item firstOpen = chest.open();
        assertNotNull(firstOpen);

        Item secondOpen = chest.open();
        assertNull(secondOpen);
    }

    @Test
    void testChestOpenedItemIsPotion() {
        Chest chest = new Chest(0, 0);
        Item item = chest.open();

        // Should be either HealthPotion or StrengthPotion
        assertTrue(
                item.getName().equals("Health Potion") ||
                        item.getName().equals("Strength Potion"));
    }
}
