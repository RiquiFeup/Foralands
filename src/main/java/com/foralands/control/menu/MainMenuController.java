package com.foralands.control.menu;

import com.foralands.Game;
import com.foralands.model.game.Island;
import com.foralands.model.game.generation.RockGenerator;
import com.foralands.model.game.generation.TreeGenerator;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import com.foralands.model.menu.RulesMenu;
import com.foralands.states.IslandState;
import com.foralands.states.RulesMenuState;

public class MainMenuController extends MenuController<MainMenu> {
    public MainMenuController(MainMenu menu) {
        super(menu);
    }

    @Override
    protected void execute(Game game, Entry entry) {
        switch (entry.getType()) {
            case START_GAME:
                game.setState(new IslandState(new Island(100, 40, new TreeGenerator(100, 140))));
                break;
            case RULES:
                game.setState(new RulesMenuState(new RulesMenu(), game.getState()));
                break;

            case EXIT:
                game.setState(null);
                break;
        }
    }
}