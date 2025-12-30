package com.foralands.model.game.items;

import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Rock;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PickaxeTest {

    @Test
    void testPickaxeCreation() {
        Pickaxe pickaxe = new Pickaxe("Wooden Pickaxe", 3);

        assertEquals("Wooden Pickaxe", pickaxe.getName());
        assertEquals(3, pickaxe.getDamage());
    }

    @Test
    void testPickaxeDamageAgainstRock() {
        Pickaxe pickaxe = new Pickaxe("Wooden Pickaxe", 3);
        Rock rock = new Rock(0, 0);

        // Pickaxe does 3x damage against rocks
        assertEquals(9, pickaxe.calculateDamageAgainst(rock));
    }

    @Test
    void testPickaxeDamageAgainstTree() {
        Pickaxe pickaxe = new Pickaxe("Wooden Pickaxe", 3);
        Tree tree = new Tree(0, 0);

        // Pickaxe does base damage against non-rocks
        assertEquals(3, pickaxe.calculateDamageAgainst(tree));
    }

    @Test
    void testPickaxeDamageAgainstMonster() {
        Pickaxe pickaxe = new Pickaxe("Wooden Pickaxe", 3);
        Monster monster = new Monster(0, 0, 20);

        // Pickaxe does base damage against non-rocks
        assertEquals(3, pickaxe.calculateDamageAgainst(monster));
    }
}
