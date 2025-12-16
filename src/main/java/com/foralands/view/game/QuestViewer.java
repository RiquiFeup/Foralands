package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.quests.Quest;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.QuestScope;

import java.util.List;

public class QuestViewer {

    public void draw(GUI gui, QuestManager questManager, int screenWidth, QuestScope activeScope) {
        List<Quest> quests = questManager.getQuests();
        int y = 1;

        String title = (activeScope == QuestScope.DUNGEON) ? "=== DUNGEON ===" : "=== QUESTS ===";
        drawRightAligned(gui, title, screenWidth, y++, "#FFFF00");
        y++;

        for (Quest quest : quests) {
            if (quest.isLocked())
                continue;

            if (quest.getScope() != activeScope && quest.getScope() != QuestScope.GLOBAL) {
                continue;
            }

            String text = quest.isCompleted() ? "[V] " + quest.getName() : "[ ] " + quest.getName();
            String color = quest.isCompleted() ? "#00FF00" : "#FFFFFF";

            drawRightAligned(gui, text, screenWidth, y++, color);

            if (!quest.isCompleted()) {
                drawRightAligned(gui, quest.getDescription(), screenWidth, y++, "#CCCCCC");
                y++;
            }
        }
    }

    private void drawRightAligned(GUI gui, String text, int screenWidth, int y, String color) {

        int x = screenWidth - text.length() - 2;
        if (x < 0)
            x = 0;

        gui.drawText(new Position(x, y), text, color);

    }
}