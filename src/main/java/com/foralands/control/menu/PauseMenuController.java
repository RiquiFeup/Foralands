package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import com.foralands.model.menu.PauseMenu;
import com.foralands.states.MainMenuState;
import com.foralands.states.State;

public class PauseMenuController extends MenuController<PauseMenu> {
    private final State savedGame;

    public PauseMenuController(PauseMenu menu, State savedGame) {
        super(menu);
        this.savedGame = savedGame;
    }

    @Override
    protected void execute(Game game, Entry entry) {
        switch (entry.getType()) {
            case RESUME:
                game.setState(savedGame);
                break;
            case MAIN_MENU:

                game.setState(new MainMenuState(new MainMenu()));
                break;
        }
    }
}