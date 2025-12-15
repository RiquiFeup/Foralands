package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.Menu;
import com.foralands.view.Viewer;

public abstract class MenuViewer<T extends Menu> extends Viewer<T> {

    public MenuViewer(T menu) {
        super(menu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.clear();
        drawBackground(gui);
        drawTitle(gui);
        drawEntries(gui);
    }

    protected void drawBackground(GUI gui) {
        gui.drawRectangle(new Position(0,0), 80, 40, "#333333", ' ');
    }

    protected void drawTitle(GUI gui) {
        gui.drawText(new Position(30, 5), getModel().getTitle(), "#FFFFFF");
    }

    protected void drawEntries(GUI gui) {
        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String text = getModel().getEntry(i).getText();
            String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF";

            if (getModel().isSelected(i)) text = "> " + text;

            gui.drawText(new Position(30, 10 + i), text, color, "#333333");
        }
    }
}