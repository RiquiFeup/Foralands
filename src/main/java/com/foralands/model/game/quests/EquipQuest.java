package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.GameEvent;
import com.foralands.model.game.quests.events.ItemEquippedEvent;

public class EquipQuest extends Quest {
    private final String targetItemName;

    public EquipQuest(String name, String description, String targetItemName) {
        super(name, description);
        this.targetItemName = targetItemName;
    }

    @Override
    public void onEvent(GameEvent event) {
        if (!canProcessEvent()) return;

        if (event instanceof ItemEquippedEvent e) {
            if (e.getItemName().equals(targetItemName)) {
                complete();
            }
        }
    }
}