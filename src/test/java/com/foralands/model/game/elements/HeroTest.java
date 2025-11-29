package com.foralands.model.game.elements;

import com.foralands.model.game.elements.Hero;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HeroTest {
    @Test
    void testHero() {
        Hero hero = new Hero(10, 10);
        assertEquals(10, hero.getPosition().getX());
        assertEquals(10, hero.getPosition().getY());
    }
}