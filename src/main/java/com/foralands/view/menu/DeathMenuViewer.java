package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.DeathMenu;

public class DeathMenuViewer extends MenuViewer<DeathMenu> {
    public DeathMenuViewer(DeathMenu menu) {
        super(menu);
    }

    @Override
    protected void drawTitle(GUI gui) {
        int x = gui.getWidth() / 2 - 110;
        int y = (gui.getHeight() / 2) - 80;
        gui.drawBigText(new Position(x, y), getModel().getTitle(), "#FF0000");    }
}