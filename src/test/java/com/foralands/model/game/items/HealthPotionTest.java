package com.foralands.model.game.items;

import com.foralands.model.game.elements.Hero;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HealthPotionTest {

    @Test
    void testHealthPotionName() {
        HealthPotion potion = new HealthPotion();
        assertEquals("Health Potion", potion.getName());
    }

    @Test
    void testHealthPotionUse() {
        HealthPotion potion = new HealthPotion();
        Hero hero = new Hero(0, 0);

        // Reduce hero health first
        hero.decreaseHealth(50);
        assertEquals(50, hero.getHealth());

        // Use potion (heals 20)
        potion.use(hero);
        assertEquals(70, hero.getHealth());
    }

    @Test
    void testHealthPotionHealsBy20() {
        HealthPotion potion = new HealthPotion();
        Hero hero = new Hero(0, 0);

        hero.decreaseHealth(30);
        int healthBefore = hero.getHealth();

        potion.use(hero);

        assertEquals(healthBefore + 20, hero.getHealth());
    }

    @Test
    void testHealthPotionCapsAt100() {
        HealthPotion potion = new HealthPotion();
        Hero hero = new Hero(0, 0);

        hero.decreaseHealth(10);
        assertEquals(90, hero.getHealth());

        potion.use(hero);
        assertEquals(100, hero.getHealth());
    }
}
