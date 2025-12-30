package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.EventType;
import com.foralands.model.game.quests.events.GameEvent;

public class EnterDungeonQuest extends Quest {

    public EnterDungeonQuest() {
        super("Explorer", "Travel to the dungeon with the portal.", QuestScope.ISLAND);
    }

    @Override
    public void onEvent(GameEvent event) {
        if (isCompleted()) return;

        if (event.getType() == EventType.DUNGEON_ENTERED) {
            complete();
        }
    }
}
