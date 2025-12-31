package com.foralands.model.game.elements;

import com.foralands.model.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PortalTest {

    @Test
    void testPortalPosition() {
        Position pos = new Position(12, 15);
        Portal portal = new Portal(pos);

        assertEquals(12, portal.getPosition().getX());
        assertEquals(15, portal.getPosition().getY());
    }

    @Test
    void testPortalPositionFromDifferentValues() {
        Position pos = new Position(0, 0);
        Portal portal = new Portal(pos);

        assertEquals(0, portal.getPosition().getX());
        assertEquals(0, portal.getPosition().getY());
    }

    @Test
    void testPortalObstacle() {
        Portal portal = new Portal(new Position(5, 5));

        assertTrue(portal.isObstacleAt(new Position(5, 6)));
        assertFalse(portal.isObstacleAt(new Position(5, 5)));
        assertFalse(portal.isObstacleAt(new Position(4, 5)));
    }
}
