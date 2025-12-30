package com.foralands.model.game.elements;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DestructibleTest {

    
    @Test
    void initialHealth() {
        Monster monster = new Monster(0, 0, 50);
        assertEquals(50, monster.getHealth());
    }

    @Test
    void decreaseHealth() {
        Monster monster = new Monster(0, 0, 50);
        monster.decreaseHealth(10);
        assertEquals(40, monster.getHealth());
    }

    @Test
    void decreaseHealthGoesNegative() {
        Monster monster = new Monster(0, 0, 10);
        monster.decreaseHealth(20);
        assertEquals(-10, monster.getHealth());
    }

    @Test
    void increaseHealth() {
        Monster monster = new Monster(0, 0, 50);
        monster.increaseHealth(10);
        assertEquals(60, monster.getHealth());
    }

    @Test
    void increaseHealthCapsAt100() {
        Monster monster = new Monster(0, 0, 90);
        monster.increaseHealth(20);
        assertEquals(100, monster.getHealth());
    }

    @Test
    void isDestroyedWhenHealthZero() {
        Monster monster = new Monster(0, 0, 10);
        monster.decreaseHealth(10);
        assertTrue(monster.isDestroyed());
    }

    @Test
    void isNotDestroyedWhenHealthPositive() {
        Monster monster = new Monster(0, 0, 10);
        assertFalse(monster.isDestroyed());
    }
}
