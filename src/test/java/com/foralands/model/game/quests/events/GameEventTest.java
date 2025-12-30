package com.foralands.model.game.quests.events;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameEventTest {

    @Test
    public void testItemCollectedEventType() {
        ItemCollectedEvent event = new ItemCollectedEvent("Wood", 10);

        assertEquals(EventType.ITEM_COLLECTED, event.getType());
        assertEquals("Wood", event.getItemName());
        assertEquals(10, event.getCurrentAmount());
    }

    @Test
    public void testItemEquippedEventType() {
        ItemEquippedEvent event = new ItemEquippedEvent("Sword");

        assertEquals(EventType.ITEM_EQUIPPED, event.getType());
        assertEquals("Sword", event.getItemName());
    }

    @Test
    public void testDungeonEnteredEventType() {
        DungeonEnteredEvent event = new DungeonEnteredEvent();

        assertEquals(EventType.DUNGEON_ENTERED, event.getType());
    }

    @Test
    public void testDungeonClearedEventType() {
        DungeonClearedEvent event = new DungeonClearedEvent();

        assertEquals(EventType.DUNGEON_CLEARED, event.getType());
    }

    @Test
    public void testChestOpenedEventType() {
        ChestOpenedEvent event = new ChestOpenedEvent();

        assertEquals(EventType.CHEST_OPENED, event.getType());
    }
}
