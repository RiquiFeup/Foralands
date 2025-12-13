package com.foralands.model.game.quests.events;

public class ItemEquippedEvent extends GameEvent {
    private final String itemName;

    public ItemEquippedEvent(String itemName) {
        super(EventType.ITEM_EQUIPPED);
        this.itemName = itemName;
    }

    public String getItemName() { return itemName; }
}