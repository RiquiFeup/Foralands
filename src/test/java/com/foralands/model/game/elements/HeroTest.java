package com.foralands.model.game.elements;

import com.foralands.model.game.items.Sword;
import com.foralands.model.game.items.Axe;
import com.foralands.model.game.items.Pickaxe;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HeroTest {
    @Test
    void testHeroPosition() {
        Hero hero = new Hero(10, 10);
        assertEquals(10, hero.getPosition().getX());
        assertEquals(10, hero.getPosition().getY());
    }

    @Test
    void testHeroInitialHealth() {
        Hero hero = new Hero(0, 0);
        assertEquals(100, hero.getHealth());
    }

    @Test
    void testHeroHeal() {
        Hero hero = new Hero(0, 0);
        hero.decreaseHealth(30);
        assertEquals(70, hero.getHealth());

        hero.heal(20);
        assertEquals(90, hero.getHealth());
    }

    @Test
    void testHeroHealCapsAt100() {
        Hero hero = new Hero(0, 0);
        hero.decreaseHealth(10);
        hero.heal(50);
        assertEquals(100, hero.getHealth());
    }

    @Test
    void testHeroInitialStrength() {
        Hero hero = new Hero(0, 0);
        assertEquals(1, hero.getStrength());
    }

    @Test
    void testHeroIncreaseStrength() {
        Hero hero = new Hero(0, 0);
        hero.increaseStrength(2);
        assertEquals(3, hero.getStrength());
    }

    @Test
    void testHeroDefaultDirection() {
        Hero hero = new Hero(0, 0);
        assertEquals(Hero.Direction.UP, hero.getDirection());
    }

    @Test
    void testHeroSetDirection() {
        Hero hero = new Hero(0, 0);
        hero.setDirection(Hero.Direction.RIGHT);
        assertEquals(Hero.Direction.RIGHT, hero.getDirection());
    }

    @Test
    void testHeroEquipment() {
        Hero hero = new Hero(0, 0);
        assertNull(hero.getEquipped());

        Sword sword = new Sword("Wooden Sword", 5);
        hero.setEquipped(sword);
        assertEquals(sword, hero.getEquipped());
    }

    @Test
    void testHeroInventoryExists() {
        Hero hero = new Hero(0, 0);
        assertNotNull(hero.getInventory());
    }

    @Test
    void testHeroQuestManagerExists() {
        Hero hero = new Hero(0, 0);
        assertNotNull(hero.getQuestManager());
    }

    @Test
    void testHeroDamageWithoutEquipment() {
        Hero hero = new Hero(0, 0);
        Monster monster = new Monster(0, 0, 10);

        assertEquals(1, hero.getDamage(monster));
    }

    @Test
    void testHeroDamageWithSwordAgainstMonster() {
        Hero hero = new Hero(0, 0);
        Sword sword = new Sword("Wooden Sword", 5);
        hero.setEquipped(sword);

        Monster monster = new Monster(0, 0, 10);

        assertEquals(15, hero.getDamage(monster));
    }

    @Test
    void testHeroDamageWithAxeAgainstTree() {
        Hero hero = new Hero(0, 0);
        Axe axe = new Axe("Wooden Axe", 4);
        hero.setEquipped(axe);

        Tree tree = new Tree(0, 0);

        assertEquals(12, hero.getDamage(tree));
    }

    @Test
    void testHeroDamageWithPickaxeAgainstRock() {
        Hero hero = new Hero(0, 0);
        Pickaxe pickaxe = new Pickaxe("Wooden Pickaxe", 3);
        hero.setEquipped(pickaxe);

        Rock rock = new Rock(0, 0);

        assertEquals(9, hero.getDamage(rock));
    }

    @Test
    void testHeroAttackState() {
        Hero hero = new Hero(0, 0);
        assertFalse(hero.isAttacking());

        hero.triggerAttack();
        assertTrue(hero.isAttacking());
    }

    @Test
    void testHeroGameStartTime() {
        long before = System.currentTimeMillis();
        Hero hero = new Hero(0, 0);
        long after = System.currentTimeMillis();

        assertTrue(hero.getGameStartTime() >= before);
        assertTrue(hero.getGameStartTime() <= after);
    }
}