package com.foralands.model;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Property
    void getLeft(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {
        assertEquals(x - 1, new Position(x, y).getLeft().getX());
        assertEquals(y, new Position(x, y).getLeft().getY());
    }

    @Property
    void getRight(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {
        assertEquals(x + 1, new Position(x, y).getRight().getX());
        assertEquals(y, new Position(x, y).getRight().getY());
    }

    @Property
    void getUp(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {
        assertEquals(x, new Position(x, y).getUp().getX());
        assertEquals(y - 1, new Position(x, y).getUp().getY());
    }

    @Property
    void getDown(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {
        assertEquals(x, new Position(x, y).getDown().getX());
        assertEquals(y + 1, new Position(x, y).getDown().getY());
    }

    @Property
    void testToString(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {
        String expected = "Position{x=" + x + ", y=" + y + "}";
        assertEquals(expected, new Position(x, y).toString());
    }


    @Property
    void testEqualsReflexive(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {

        assertEquals(new Position(x, y), new Position(x, y));
    }

    @Property
    void testNotEquals(@ForAll @IntRange(min = -1_000_000, max = 1_000_000) int x, @ForAll @IntRange(min = -1_000_000, max = 1_000_000) int y) {

        assertNotEquals(new Position(x, y), new Position(x + 1, y));
        assertNotEquals(new Position(x, y), new Position(x, y + 1));
    }


    @Test
    void testEqualsEdgeCases() {
        Position p = new Position(1, 1);

        assertEquals(p, p);
        assertNotEquals( null, p);
        assertNotEquals( "String", p);
    }
}