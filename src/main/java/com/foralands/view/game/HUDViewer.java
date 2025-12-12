package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public class HUDViewer {
    public void draw(Hero hero, GUI gui) {
        gui.drawText(new Position(1, 1), "HP: " + hero.getHealth(), "#FF0000");

        if (hero.getEquipped() != null) {
            String itemName = hero.getEquipped().getName();
            gui.drawText(new Position(1, 2), "Equipped: " + itemName, "#FFFFFF");
        }
    }
}
