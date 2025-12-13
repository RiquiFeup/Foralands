package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.quests.Quest;
import com.foralands.model.game.quests.QuestManager;
import java.util.List;

public class QuestViewer {

    public void draw(GUI gui, QuestManager questManager, int screenWidth) {
        List<Quest> quests = questManager.getQuests();
        int y = 1;

        // Título Amarelo
        drawRightAligned(gui, "=== MISSÕES ===", screenWidth, y++, "#FFFF00");
        y++; // Linha vazia

        for (Quest quest : quests) {

            // SEGREDO DA LISTA SEQUENCIAL:
            // Se estiver bloqueada (pré-requisito não feito), não desenha.
            if (quest.isLocked()) continue;

            String text;
            String color;

            if (quest.isCompleted()) {
                text = "[V] " + quest.getName();
                color = "#00FF00"; // Verde
            } else {
                text = "[ ] " + quest.getName();
                color = "#FFFFFF"; // Branco
            }

            // Desenha a quest limpando o lixo atrás
            drawRightAligned(gui, text, screenWidth, y++, color);

            // Descrição (só mostramos a da quest atual para focar o jogador)
            if (!quest.isCompleted()) {
                drawRightAligned(gui, quest.getDescription(), screenWidth, y++, "#CCCCCC");
                y++;
            }
        }
    }

    private void drawRightAligned(GUI gui, String text, int screenWidth, int y, String color) {

        int x = screenWidth - text.length() - 2;
        if (x < 0) x = 0;

        gui.drawText(new Position(x, y), text, color);

    }
}