package com.foralands.model.game.elements;

import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RockTest {

    @Test
    void testRockPosition() {
        Rock rock = new Rock(3, 7);
        assertEquals(3, rock.getPosition().getX());
        assertEquals(7, rock.getPosition().getY());
    }

    @Test
    void testRockInitialHealth() {
        Rock rock = new Rock(0, 0);
        assertEquals(6, rock.getHealth());
    }

    @Test
    void testRockGetLoot() {
        Rock rock = new Rock(0, 0);
        Item loot = rock.getLoot();

        assertNotNull(loot);
        assertTrue(loot instanceof Resource);
        assertEquals("Stone", loot.getName());
        assertEquals(2, ((Resource) loot).getQuantity());
    }

    @Test
    void testRockIsDestructible() {
        Rock rock = new Rock(0, 0);
        assertFalse(rock.isDestroyed());

        rock.decreaseHealth(6);
        assertTrue(rock.isDestroyed());
    }
}
