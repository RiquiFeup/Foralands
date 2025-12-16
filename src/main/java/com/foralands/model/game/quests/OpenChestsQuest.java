package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.EventType;
import com.foralands.model.game.quests.events.GameEvent;

public class OpenChestsQuest extends Quest {

    private int chestsOpened;
    private final int requiredChests;

    public OpenChestsQuest(int requiredChests) {
        super("Treasure Hunter", "Open " + requiredChests + (requiredChests == 1 ? " chest." : " chests."),
                QuestScope.DUNGEON);
        this.requiredChests = requiredChests;
    }

    @Override
    public void onEvent(GameEvent event) {
        if (isCompleted())
            return;
        if (event.getType() == EventType.CHEST_OPENED) {
            chestsOpened++;
            if (chestsOpened >= requiredChests) {
                complete();
            }
        }
    }
}
