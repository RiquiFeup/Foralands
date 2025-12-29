package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public class HUDViewer {

    public void draw(Hero hero, GUI gui, String titleColor, String textColor) {
        int Y_POS = gui.getHeight() - 15;

        long elapsedMillis = System.currentTimeMillis() - hero.getGameStartTime();
        long elapsedSeconds = elapsedMillis / 1000;
        String timerText = String.format("Time:%02d:%02d", elapsedSeconds / 60, elapsedSeconds % 60);
        gui.drawText(new Position(10, Y_POS - 20), timerText, titleColor, "#000000");


        gui.drawRectangle(new Position(0, Y_POS - 5), gui.getWidth(), 1, "#333333", '-');

        gui.drawText(new Position(10, Y_POS), "HP:" + hero.getHealth(), "#FF0000", "#000000");


        String weaponName = (hero.getEquipped() != null) ? hero.getEquipped().getName() : "Fists";
        String weaponColor = (hero.getEquipped() != null) ? "#FFFF00" : "#AAAAAA";
        gui.drawText(new Position(120, Y_POS), "Weapon:" + weaponName, weaponColor, "#000000");

        int helpX = gui.getWidth() - 210;
        gui.drawText(new Position(helpX, Y_POS), "[I]Inv [Q]Quest [Esc]Pause", "#00FF00", "#000000");
    }
}