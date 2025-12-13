package com.foralands.model.game.quests;
import com.foralands.model.game.quests.events.GameEvent;

public interface QuestObserver {
    void onEvent(GameEvent event);
}