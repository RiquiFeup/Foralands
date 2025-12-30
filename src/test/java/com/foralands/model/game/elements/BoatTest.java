package com.foralands.model.game.elements;

import com.foralands.model.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoatTest {

    @Test
    void testBoatPosition() {
        Position pos = new Position(12, 15);
        Boat boat = new Boat(pos);

        assertEquals(12, boat.getPosition().getX());
        assertEquals(15, boat.getPosition().getY());
    }

    @Test
    void testBoatPositionFromDifferentValues() {
        Position pos = new Position(0, 0);
        Boat boat = new Boat(pos);

        assertEquals(0, boat.getPosition().getX());
        assertEquals(0, boat.getPosition().getY());
    }
}
