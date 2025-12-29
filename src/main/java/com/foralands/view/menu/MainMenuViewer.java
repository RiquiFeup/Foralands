package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.MainMenu;
import com.foralands.view.menu.MenuViewer;

public class MainMenuViewer extends MenuViewer<MainMenu> {
    public MainMenuViewer(MainMenu menu) {
        super(menu);
    }

    @Override
    protected void drawTitle(GUI gui) {

        gui.drawBigText(new Position(170, 50), getModel().getTitle(), "#FFFF00");
    }
}