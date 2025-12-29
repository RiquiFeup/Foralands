package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import com.foralands.model.menu.WinMenu;
import com.foralands.states.MainMenuState;

public class WinMenuController extends MenuController<WinMenu> {
    public WinMenuController(WinMenu menu) {
        super(menu);
    }

    @Override
    protected void execute(Game game, Entry entry) {
        switch (entry.getType()) {
            case MAIN_MENU:
                game.setState(new MainMenuState(new MainMenu()));
                break;
            case EXIT:
                game.setState(null);
                break;
        }
    }
}