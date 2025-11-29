package com.foralands;

import com.foralands.gui.LanternaGUI;
import com.foralands.model.game.Island;
import com.foralands.states.GameState;
import com.foralands.states.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {

    private final LanternaGUI gui;
    private State state;

    public Game() throws IOException, FontFormatException, URISyntaxException {
        this.gui = new LanternaGUI(140,65 );

        // Criar a ilha inicial
        Island island = new Island(140, 65);

        // Estado inicial é o único estado: GameState
        this.state = new GameState(island);
    }

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();
    }

    public void setState(State state) {
        this.state = state;
    }

    private void start() throws IOException {
        int FPS = 30;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();

            state.step(this, gui, startTime);

            long elapsed = System.currentTimeMillis() - startTime;
            long sleep = frameTime - elapsed;

            if (sleep > 0) {
                try {
                    Thread.sleep(sleep);
                } catch (InterruptedException ignored) {}
            }
        }

        gui.close();
    }
}