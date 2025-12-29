package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.ChestOpenedEvent;
import com.foralands.model.game.quests.events.GameEvent;

public class CollectorQuest extends Quest {
    private int collectedCount = 0;
    private int targetCount = 1;

    public CollectorQuest() {
        super("Treasure Hunter", "Open all chests", QuestScope.DUNGEON);
    }

    public void setTargetCount(int targetCount) {
        this.targetCount = Math.max(1, targetCount); // At least 1
        this.description = "Open " + targetCount + " chests (" + collectedCount + "/" + targetCount + ")";
    }

    @Override
    public void onEvent(GameEvent event) {
        if (event instanceof ChestOpenedEvent) {
            collectedCount++;
            this.description = "Open " + targetCount + " chests (" + collectedCount + "/" + targetCount + ")";
            if (collectedCount >= targetCount) {
                complete();
            }
        }
    }
}