package com.foralands.model.game.elements;

import com.foralands.model.game.items.Equipment;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Tool;
import com.foralands.model.game.quests.QuestManager;

public class Hero extends Destructible {
    private Direction direction;
    private Equipment equipped;
    private final Inventory inventory;
    private final QuestManager questManager;
    private int strength;
    private final long gameStartTime;
    private long lastAttackTime = 0;


    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public Hero(int x, int y) {
        super(x, y, 100);
        this.direction = Direction.UP;
        this.equipped = null;
        this.inventory = new Inventory(20);
        this.questManager = new QuestManager();
        this.strength = 1;
        this.gameStartTime = System.currentTimeMillis();
    }

    public long getGameStartTime() {
        return gameStartTime;
    }


    public void triggerAttack() {
        this.lastAttackTime = System.currentTimeMillis();
    }

    public boolean isAttacking() {
        return System.currentTimeMillis() - this.lastAttackTime < 180;
    }

    public void heal(int amount) {
        increaseHealth(amount);
    }

    public void increaseStrength(int amount) {
        this.strength += amount;
    }

    public QuestManager getQuestManager() {
        return questManager;
    }

    public int getStrength() {
        return strength;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Equipment getEquipped() { return equipped; }

    public void setEquipped(Equipment equipment) { this.equipped = equipment; }

    public Inventory getInventory() {
        return inventory;
    }

    public int getDamage(Destructible target) {
        int totalDamage = this.strength;

        if (equipped instanceof Tool) {
            totalDamage += ((Tool) equipped).calculateDamageAgainst(target) - 1;
        }

        return totalDamage;
    }
}