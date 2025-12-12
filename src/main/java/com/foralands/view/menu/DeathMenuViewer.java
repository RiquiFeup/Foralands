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
        gui.drawText(new Position(35, 8), getModel().getTitle(), "#FF0000");
    }
}
