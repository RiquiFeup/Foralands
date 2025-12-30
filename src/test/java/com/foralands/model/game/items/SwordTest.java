package com.foralands.model.game.items;

import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Rock;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SwordTest {

    @Test
    void testSwordCreation() {
        Sword sword = new Sword("Wooden Sword", 5);

        assertEquals("Wooden Sword", sword.getName());
        assertEquals(5, sword.getDamage());
    }

    @Test
    void testSwordDamageAgainstMonster() {
        Sword sword = new Sword("Wooden Sword", 5);
        Monster monster = new Monster(0, 0, 20);

        // Sword does 3x damage against monsters
        assertEquals(15, sword.calculateDamageAgainst(monster));
    }

    @Test
    void testSwordDamageAgainstTree() {
        Sword sword = new Sword("Wooden Sword", 5);
        Tree tree = new Tree(0, 0);

        // Sword does base damage against non-monsters
        assertEquals(5, sword.calculateDamageAgainst(tree));
    }

    @Test
    void testSwordDamageAgainstRock() {
        Sword sword = new Sword("Wooden Sword", 5);
        Rock rock = new Rock(0, 0);

        // Sword does base damage against non-monsters
        assertEquals(5, sword.calculateDamageAgainst(rock));
    }
}
