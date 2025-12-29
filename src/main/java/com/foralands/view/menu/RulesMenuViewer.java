package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.RulesMenu;
import com.foralands.view.Viewer;

public class RulesMenuViewer extends Viewer<RulesMenu> {

    public RulesMenuViewer(RulesMenu menu) {
        super(menu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawRectangle(new Position(0, 0), gui.getWidth(), gui.getHeight(), "#000000", ' ');

        int y = 30;
        int LH = 25;

        gui.drawBigText(new Position((gui.getWidth() / 2) - 220, y), "=== RULES & CONTROLS ===", "#00FF00");
        y += 50;

        int margin = 40;
        gui.drawText(new Position(margin, y), "OBJECTIVE:", "#FFFF00", "#000000");
        y += LH;
        gui.drawText(new Position(margin, y), "- Gather resources, upgrade gear, explore dungeons.", "#CCCCCC",
                "#000000");
        y += LH;
        gui.drawText(new Position(margin, y), "- Complete quests to unlock new areas.", "#CCCCCC", "#000000");
        y += 50;


        gui.drawText(new Position(margin, y), "CONTROLS:", "#FFFF00", "#000000");
        y += LH + 10;

        int col1 = margin + 20;
        int col2 = margin + 200;


        drawKey(gui, col1, y, "WASD", "Move");
        drawKey(gui, col2, y, "SPACE", "Attack");
        y += 30;


        drawKey(gui, col1, y, "I", "Inventory");
        drawKey(gui, col2, y, "P", "Shop");
        y += 30;


        drawKey(gui, col1, y, "Q", "Quests");
        drawKey(gui, col2, y, "H/B", "Potions");
        y += 30;


        drawKey(gui, col1, y, "ENTER", "Interact");
        drawKey(gui, col2, y, "ESC", "Back");


        int footerY = gui.getHeight()-120;
        int footerX = gui.getWidth()-300;
        gui.drawText(new Position(footerX,footerY), "Press [ESC] to return", "#666666");
    }

    private void drawKey(GUI gui, int x, int y, String key, String desc) {
        gui.drawText(new Position(x, y), "[" + key + "]", "#FFD700", "#000000");
        gui.drawText(new Position(x + 70, y), desc, "#FFFFFF", "#000000");
    }
}