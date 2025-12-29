package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.Entry; // A tua classe Entry
import com.foralands.model.menu.InventoryMenu;
import com.foralands.view.Viewer;

public class InventoryViewer extends Viewer<InventoryMenu> {

    public InventoryViewer(InventoryMenu model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        int w = gui.getWidth();
        int h = gui.getHeight();


        int panelW = 300;
        int panelH = 200;
        int startX = (w - panelW) / 2;
        int startY = (h - panelH) / 2;

        gui.drawRectangle(new Position(startX, startY), panelW, panelH, "#222222", ' ');
        gui.drawText(new Position(startX + 10, startY + 10), "--- INVENTORY ---", "#FFFFFF", "#000000");

        int lineHeight = 15;

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            Entry entry = getModel().getEntry(i);
            String text = entry.getText();

            Position pos = new Position(startX + 20, startY + 40 + (i * lineHeight));

            if (getModel().isSelected(i)) {
                gui.drawText(pos, "> " + text, "#FFD700", "#222222");
            } else {
                gui.drawText(pos, "  " + text, "#FFFFFF", "#222222");
            }
        }

        int yFooter = startY + panelH - 20;
        gui.drawText(new Position(startX + 10, yFooter), "[ESC] Close   [ENTER] Equip", "#AAAAAA", "#222222");
    }
}