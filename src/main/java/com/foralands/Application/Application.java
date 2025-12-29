package com.foralands.Application;

import com.foralands.gui.GUI;
import com.foralands.gui.LanternaGUIFactory;

public class Application {
    public static void main(String[] args) {
        try {
            GUI gui = new LanternaGUIFactory().createGUI();

            Game game = new Game(gui);

            game.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}