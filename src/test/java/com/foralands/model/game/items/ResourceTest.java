package com.foralands.model.game.items;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResourceTest {

    @Test
    void testResourceCreation() {
        Resource resource = new Resource("Wood", 5);

        assertEquals("Wood", resource.getName());
        assertEquals(5, resource.getQuantity());
    }

    @Test
    void testAddQuantity() {
        Resource resource = new Resource("Stone", 3);
        resource.addQuantity(2);

        assertEquals(5, resource.getQuantity());
    }

    @Test
    void testRemoveQuantity() {
        Resource resource = new Resource("Wood", 10);
        resource.removeQuantity(4);

        assertEquals(6, resource.getQuantity());
    }

    @Test
    void testRemoveQuantityCanGoNegative() {
        Resource resource = new Resource("Wood", 2);
        resource.removeQuantity(5);

        assertEquals(-3, resource.getQuantity());
    }

    @Test
    void testToString() {
        Resource resource = new Resource("Wood", 7);

        assertEquals("Wood x7", resource.toString());
    }
}
