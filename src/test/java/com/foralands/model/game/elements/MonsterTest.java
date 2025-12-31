package com.foralands.model.game.elements;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MonsterTest {

    @Test
    void testMonsterPosition() {
        Monster monster = new Monster(5, 10, 30);
        assertEquals(5, monster.getPosition().getX());
        assertEquals(10, monster.getPosition().getY());
    }

    @Test
    void testMonsterHealth() {
        Monster monster = new Monster(0, 0, 30);
        assertEquals(30, monster.getHealth());
    }

    @Test
    void testMonsterInheritsDestructible() {
        Monster monster = new Monster(0, 0, 10);
        monster.decreaseHealth(5);
        assertEquals(5, monster.getHealth());
        assertFalse(monster.isDestroyed());

        monster.decreaseHealth(5);
        assertTrue(monster.isDestroyed());
    }

    @Test
    void testMonsterInteraction() {
        Monster monster = new Monster(0, 0, 10);
        assertTrue(monster.interact(null));
    }

    @Test
    void testMonsterObstacle() {
        Monster monster = new Monster(0, 0, 10);
        assertFalse(monster.isObstacleAt(null));
    }
}
