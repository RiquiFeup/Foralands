package com.foralands.model.game.items;

import com.foralands.model.game.elements.Hero;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StrengthPotionTest {

    @Test
    void testStrengthPotionName() {
        StrengthPotion potion = new StrengthPotion();
        assertEquals("Strength Potion", potion.getName());
    }

    @Test
    void testStrengthPotionUse() {
        StrengthPotion potion = new StrengthPotion();
        Hero hero = new Hero(0, 0);

        assertEquals(1, hero.getStrength());

        potion.use(hero);
        assertEquals(2, hero.getStrength());
    }

    @Test
    void testStrengthPotionIncreasesBy1() {
        StrengthPotion potion = new StrengthPotion();
        Hero hero = new Hero(0, 0);

        int strengthBefore = hero.getStrength();
        potion.use(hero);

        assertEquals(strengthBefore + 1, hero.getStrength());
    }

    @Test
    void testMultipleStrengthPotions() {
        StrengthPotion potion1 = new StrengthPotion();
        StrengthPotion potion2 = new StrengthPotion();
        Hero hero = new Hero(0, 0);

        potion1.use(hero);
        potion2.use(hero);

        assertEquals(3, hero.getStrength());
    }
}
