package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.PauseMenu;

public class PauseMenuViewer extends MenuViewer<PauseMenu> {

    public PauseMenuViewer(PauseMenu menu) {
        super(menu);
    }

    @Override
    protected void drawBackground(GUI gui) {

        gui.drawRectangle(new Position(20, 10), 40, 15, "#2E2E2E", ' ');

    }

    @Override
    protected void drawTitle(GUI gui) {

        gui.drawText(new Position(35, 12), getModel().getTitle(), "#FF0000", "#2E2E2E");
    }

    @Override
    protected void drawEntries(GUI gui) {
        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String text = getModel().getEntry(i).getText();
            String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF";
            String indicator = getModel().isSelected(i) ? "> " : "  ";


            gui.drawText(new Position(30, 16 + i), indicator + text, color, "#2E2E2E");
        }
    }
}