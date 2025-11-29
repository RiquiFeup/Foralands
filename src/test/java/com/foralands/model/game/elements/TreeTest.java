package com.foralands.model.game.elements;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TreeTest {
    @Test
    void testTree() {
        Tree tree = new Tree(5, 5);
        assertEquals(5, tree.getPosition().getX());
        assertEquals(5, tree.getPosition().getY());
    }
}