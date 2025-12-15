package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.DungeonClearedEvent;
import com.foralands.model.game.quests.events.EventType;
import com.foralands.model.game.quests.events.GameEvent;

public class DungeonClearQuest extends Quest {

    public DungeonClearQuest() {
        super("Limpeza Profunda", "Mata todos os monstros da Dungeon.", QuestScope.DUNGEON);
    }

    @Override
    public void onEvent(GameEvent event) {
        if (isCompleted()) return;
        if (event.getType() == EventType.DUNGEON_CLEARED) {
            complete();
        }
    }
}