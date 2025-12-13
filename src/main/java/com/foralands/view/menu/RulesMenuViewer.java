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
        // --- TÍTULO ---
        gui.drawText(new Position(5, 2), "=== RULES & CONTROLS ===", "#00FF00", "#000000");

        gui.drawText(new Position(3, 4), "Objective:", "#FFFF00", "#000000");

        gui.drawText(new Position(3, 5), "Start on an island, gather wood & complete quests.", "#CCCCCC", "#000000");

        gui.drawText(new Position(3, 6), "Buy tools, explore dungeons, and loot treasures.", "#CCCCCC", "#000000");

        gui.drawText(new Position(3, 7), "Return with resources to upgrade your items and progress!", "#CCCCCC", "#000000");

        gui.drawText(new Position(3, 9), "Controls:", "#FFFF00", "#000000");

        drawKey(gui, 8, 11, "W", "Move Up");
        drawKey(gui, 3, 12, "A", "");
        drawKey(gui, 8, 12, "S", "");
        drawKey(gui, 13, 12, "D", "Move Left/Down/Right");

        drawKey(gui, 3, 14, "SPACE", "Attack");
        drawKey(gui, 3, 16, "ENTER", "Interact / Select");

        drawKey(gui, 3, 18, "I", "Inventory");
        drawKey(gui, 3, 19, "P", "Open Shop");
        drawKey(gui, 3, 20, "H", "Consume Health Potion");
        drawKey(gui, 3, 21, "J", "Consume Strength Potion");
        drawKey(gui, 3, 22, "Q", "Toggle Quests");


        gui.drawText(new Position(3, 25), "--- CREDITS ---", "#00FF00", "#000000");
        gui.drawText(new Position(3, 27), "[Afonso Cabral]", "#FFFFFF", "#000000");
        gui.drawText(new Position(3, 28), "[Henrique Pereira]", "#FFFFFF", "#000000");
        gui.drawText(new Position(3, 29), "[Pedro Monteiro]", "#FFFFFF", "#000000");

        gui.drawText(new Position(5, 31), "Press [ESC] to return", "#666666", "#000000");
    }


    private void drawKey(GUI gui, int x, int y, String key, String description) {
        String keyShape = "[ " + key + " ]";

        gui.drawText(new Position(x, y), keyShape, "#FFD700", "#000000");

        if (!description.isEmpty()) {
            gui.drawText(new Position(x + keyShape.length() + 2, y), description, "#AAAAAA", "#000000");
        }
    }
}