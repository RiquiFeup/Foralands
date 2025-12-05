package com.foralands.control.menu;

import com.foralands.Game;
import com.foralands.model.game.Island;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import com.foralands.states.GameState;

public class MainMenuController extends MenuController<MainMenu> {
    public MainMenuController(MainMenu menu) {
        super(menu);
    }

    @Override
    protected void execute(Game game, Entry entry) {
        switch (entry.getType()) {
            case START_GAME:
                game.setState(new GameState(new Island(100, 40)));
                break;
            case EXIT:
                game.setState(null);
                break;
        }
    }
}