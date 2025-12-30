package com.foralands.model.game.items;

import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Rock;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AxeTest {

    @Test
    void testAxeCreation() {
        Axe axe = new Axe("Wooden Axe", 4);

        assertEquals("Wooden Axe", axe.getName());
        assertEquals(4, axe.getDamage());
    }

    @Test
    void testAxeDamageAgainstTree() {
        Axe axe = new Axe("Wooden Axe", 4);
        Tree tree = new Tree(0, 0);

        // Axe does 3x damage against trees
        assertEquals(12, axe.calculateDamageAgainst(tree));
    }

    @Test
    void testAxeDamageAgainstMonster() {
        Axe axe = new Axe("Wooden Axe", 4);
        Monster monster = new Monster(0, 0, 20);

        // Axe does base damage against non-trees
        assertEquals(4, axe.calculateDamageAgainst(monster));
    }

    @Test
    void testAxeDamageAgainstRock() {
        Axe axe = new Axe("Wooden Axe", 4);
        Rock rock = new Rock(0, 0);

        // Axe does base damage against non-trees
        assertEquals(4, axe.calculateDamageAgainst(rock));
    }
}
