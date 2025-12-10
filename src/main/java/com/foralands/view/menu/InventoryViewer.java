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

        gui.drawText(new Position(5, 5), "--- INVENTORY ---", "#FFFFFF", "#000000");


        for (int i = 0; i < getModel().getNumberEntries(); i++) {

            Entry entry = getModel().getEntry(i);
            String text = entry.getText();


            Position pos = new Position(6, 7 + i);


            if (getModel().isSelected(i)) {

                gui.drawText(pos, "> " + text, "#FFD700", "#000000");
            } else {

                gui.drawText(pos, "  " + text, "#FFFFFF", "#000000");
            }
        }

        int yFooter = 7 + getModel().getNumberEntries() + 2;
        gui.drawText(new Position(5, yFooter), "[ESC] Close   [ENTER] Equip", "#AAAAAA", "#000000");
    }
}