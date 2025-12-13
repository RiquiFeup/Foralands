package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.GameEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;

public class CollectionQuest extends Quest {
    private final String targetItem;
    private final int targetAmount;

    public CollectionQuest(String name, String desc, String item, int amount) {
        super(name, desc);
        this.targetItem = item;
        this.targetAmount = amount;
    }

    @Override
    public void onEvent(GameEvent event) {
        if (isCompleted()) return;
        if (!canProcessEvent()) return;

        if (event instanceof ItemCollectedEvent e) {
            if (e.getItemName().equals(targetItem) && e.getCurrentAmount() >= targetAmount) {
                complete();
            }
        }
    }
}