package com.foralands.model.game.quests.events;

public class DungeonClearedEvent extends GameEvent {
    public DungeonClearedEvent() {
        super(EventType.DUNGEON_CLEARED);
    }
}