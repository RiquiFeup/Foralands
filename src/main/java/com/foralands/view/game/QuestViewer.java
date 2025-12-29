package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.game.quests.Quest;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.QuestScope;
import java.util.List;

public class QuestViewer {

    public void draw(GUI gui, QuestManager questManager, int screenWidth, QuestScope activeScope) {
        List<Quest> quests = questManager.getQuests();
        int y = 20;
        int LH = 18;
        String title = (activeScope == QuestScope.DUNGEON) ? "=== MASMORRA ===" : "=== MISSOES ===";
        gui.drawRightAligned(y, title, "#FFFF00");
        y += 25;

        for (Quest quest : quests) {
            if (quest.isLocked())
                continue;
            if (activeScope == QuestScope.DUNGEON) {
                if (quest.getScope() != QuestScope.DUNGEON && quest.getScope() != QuestScope.GLOBAL)
                    continue;
            } else {
                if (quest.getScope() != activeScope && quest.getScope() != QuestScope.GLOBAL && !quest.isCompleted())
                    continue;
            }

            String icon = quest.isCompleted() ? "[V] " : "[ ] ";
            String color = quest.isCompleted() ? "#00FF00" : "#FFFFFF";

            gui.drawRightAligned(y, icon + quest.getName(), color);
            y += LH;

            if (!quest.isCompleted()) {
                gui.drawRightAligned(y, quest.getDescription(), "#AAAAAA");
                y += LH + 5;
            }
        }
    }
}