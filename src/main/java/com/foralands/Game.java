package com.foralands;

import com.foralands.gui.LanternaGUI;
import com.foralands.states.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {

    private State state;
    private final LanternaGUI gui;

    public Game() throws IOException, URISyntaxException, FontFormatException {
        this.gui = new LanternaGUI(20,20);

        //falta completar GameState//
    }

    public static void main(String[] args) throws IOException, URISyntaxException, FontFormatException {
        new Game().start();
    }

    private void start() throws IOException {
        while (this.state != null) {

            //falta state step//

        }
        gui.close();
    }

    public void setState(State state) {
        this.state = state;
    }
}