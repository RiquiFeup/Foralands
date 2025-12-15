package com.foralands.model.game.elements;

import com.foralands.model.game.items.HealthPotion;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.StrengthPotion;

import java.util.Random;

public class Chest extends Element {
    private boolean isOpened;

    public Chest(int x, int y) {
        super(x, y);
        this.isOpened = false;
    }

    public boolean isOpened() {
        return isOpened;
    }

    public Item open() {
        if (isOpened) return null;
        isOpened = true;

        if (Math.random() < 0.7) {
            return new HealthPotion();
        } else {
            return new StrengthPotion();
        }
    }
}