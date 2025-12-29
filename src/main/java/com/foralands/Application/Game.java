package com.foralands.Application;
import com.foralands.gui.GUI;
import com.foralands.model.menu.MainMenu;
import com.foralands.states.MainMenuState;
import com.foralands.states.State;

import java.io.IOException;

public class Game {

    private final GUI gui;
    private State state;

    public Game(GUI gui) {
        this.gui = gui;
        this.state = new MainMenuState(new MainMenu());
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return this.state;
    }

    public void start() throws IOException {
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
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        gui.close();
    }
}