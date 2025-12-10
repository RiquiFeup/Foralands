package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Element;
import com.foralands.model.game.items.Equipment;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Tool;

public class Hero extends Destructible {
    private Direction direction;
    private Equipment equipped;
    private final Inventory inventory;


    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public Hero(int x, int y) {
        super(x, y, 100);
        this.direction = Direction.UP;
        this.equipped = null;
        this.inventory = new Inventory(20);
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

        if (equipped == null) {
            return 1;
        }

        if (equipped instanceof Tool) {
            return ((Tool) equipped).calculateDamageAgainst(target);
        }

        return 1;
    }
}
