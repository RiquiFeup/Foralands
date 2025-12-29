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
        gui.drawRectangle(new Position(0, 0), gui.getWidth(), gui.getHeight(), "#333333", ' ');
    }

    protected void drawTitle(GUI gui) {
        int x = gui.getWidth() / 2 - (getModel().getTitle().length() * 10);
        int y = gui.getHeight() / 5;
        gui.drawBigText(new Position(x, y), getModel().getTitle(), "#FFFFFF");
    }

    protected void drawEntries(GUI gui) {
        int startY = gui.getHeight() / 2;
        int lineHeight = 25;

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            String text = getModel().getEntry(i).getText();
            String color = getModel().isSelected(i) ? "#FFD700" : "#FFFFFF";

            if (getModel().isSelected(i))
                text = "> " + text;

            int x = gui.getWidth() / 2 - (text.length() * 10);

            gui.drawBigText(new Position(x, startY + (i * lineHeight)), text, color);
        }
    }
}