package com.foralands.model.game.quests.events;

public class ItemCollectedEvent extends GameEvent {
    private final String itemName;
    private final int currentAmount;

    public ItemCollectedEvent(String itemName, int currentAmount) {
        super(EventType.ITEM_COLLECTED);
        this.itemName = itemName;
        this.currentAmount = currentAmount;
    }

    public String getItemName() { return itemName; }
    public int getCurrentAmount() { return currentAmount; }
}