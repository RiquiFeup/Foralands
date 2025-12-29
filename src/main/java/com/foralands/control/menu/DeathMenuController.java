package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.model.game.Island;
import com.foralands.model.game.generation.TreeGenerator;
import com.foralands.model.menu.DeathMenu;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import com.foralands.states.IslandState;
import com.foralands.states.MainMenuState;

public class DeathMenuController extends MenuController<DeathMenu> {
    public DeathMenuController(DeathMenu menu) {
        super(menu);
    }

    @Override
    protected void execute(Game game, Entry entry) {
        switch (entry.getType()) {
            case PLAY_AGAIN:
                game.setState(new IslandState(new Island(20, 12, new TreeGenerator(20, 40))));
                break;
            case MAIN_MENU:
                game.setState(new MainMenuState(new MainMenu()));
                break;
            case EXIT:
                game.setState(null);
                break;
        }
    }
}