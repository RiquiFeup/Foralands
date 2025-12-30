package com.foralands.model.game.elements;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TreeTest {
    @Test
    void testTreePosition() {
        Tree tree = new Tree(5, 5);
        assertEquals(5, tree.getPosition().getX());
        assertEquals(5, tree.getPosition().getY());
    }

    @Test
    void testTreeInitialHealth() {
        Tree tree = new Tree(0, 0);
        assertEquals(3, tree.getHealth());
    }

    @Test
    void testTreeGetLoot() {
        Tree tree = new Tree(0, 0);
        Item loot = tree.getLoot();

        assertNotNull(loot);
        assertTrue(loot instanceof Resource);
        assertEquals("Wood", loot.getName());
        assertEquals(2, ((Resource) loot).getQuantity());
    }

    @Test
    void testTreeIsDestructible() {
        Tree tree = new Tree(0, 0);
        assertFalse(tree.isDestroyed());

        tree.decreaseHealth(3);
        assertTrue(tree.isDestroyed());
    }
}