package com.foralands;

import com.foralands.gui.LanternaGUI;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.menu.MainMenu;
import com.foralands.states.MainMenuState;
import com.foralands.states.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {

    private final QuestManager questManager;
    private final LanternaGUI gui;
    private State state;

    public Game() throws IOException, FontFormatException, URISyntaxException {
        this.gui = new LanternaGUI(100, 40);
        this.state = new MainMenuState(new MainMenu());
        this.questManager = new QuestManager();
    }

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return this.state;
    }

    public QuestManager getQuestManager() {
        return this.questManager;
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