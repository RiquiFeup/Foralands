package com.foralands.model.game.elements;

import com.foralands.model.Position;
import com.foralands.model.game.items.HealthPotion;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.StrengthPotion;
import com.foralands.model.game.items.ItemRegistry;
import com.foralands.model.game.quests.events.ChestOpenedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;

public class Chest extends Element implements Interactable {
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

        if (Math.random() < 0.5) {
            return new HealthPotion();
        } else {
            return new StrengthPotion();
        }
    }

    @Override
    public boolean isObstacleAt(Position pos) {
        return this.getPosition().getDown().equals(pos);
    }

    @Override
    public boolean interact(Hero hero) {
        if (isOpened) return false;

        Item loot = this.open();
        if (loot != null) {
            hero.getInventory().add(loot);
            hero.getQuestManager().notify(new ItemCollectedEvent(
                    loot.getName(),
                    hero.getInventory().ResourceQuantity(loot.getName())));
            hero.getQuestManager().notify(new ChestOpenedEvent());
        }
        return true;
    }
}