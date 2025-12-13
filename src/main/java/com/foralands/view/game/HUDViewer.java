package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public class HUDViewer {
    private static final int Y_POS = 39;

    public void draw(Hero hero, GUI gui) {

        gui.drawText(new Position(0, Y_POS - 1), "----------------------------------------------------------------------------------------------------", "#333333");

        gui.drawText(new Position(11, Y_POS), "HP: " + hero.getHealth(), "#FF0000"); // Red

        gui.drawText(new Position(20, Y_POS), "|", "#555555"); // Separador cinzento

        String weaponName = "Fists";
        String weaponColor = "#AAAAAA";

        if (hero.getEquipped() != null) {
            weaponName = hero.getEquipped().getName();
            weaponColor = "#FFFF00";
        }

        gui.drawText(new Position(24, Y_POS), "Current Weapon: " + weaponName, weaponColor);

        gui.drawText(new Position(49, Y_POS), "|", "#555555");

        String posText = "Pos: " + hero.getPosition().getX() + "," + hero.getPosition().getY();

        gui.drawText(new Position(52, Y_POS), posText, "#FFFFFF");
        
        gui.drawText(new Position(67, Y_POS), "[I] Inventory  [P] Shop", "#00FF00");
    }
}