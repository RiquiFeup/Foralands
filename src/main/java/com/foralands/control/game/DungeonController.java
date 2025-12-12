package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.menu.DeathMenu;
import com.foralands.model.menu.PauseMenu;
import com.foralands.states.DeathMenuState;
import com.foralands.states.PauseMenuState;

import java.io.IOException;

public class DungeonController extends Controller<Dungeon> {

    private final HeroController heroController;

    public DungeonController(Dungeon dungeon) {
        super(dungeon);
        this.heroController = new HeroController(dungeon);
    }

    public DungeonController(Dungeon dungeon, HeroController heroController) {
        super(dungeon);
        this.heroController = heroController;
    }
    
    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.QUIT) {
            game.setState(new PauseMenuState(new PauseMenu(), game.getState()));
        } else {
            heroController.step(game, action, time);
            if (getModel().getHero().getHealth() <= 0) {
                game.setState(new DeathMenuState(new DeathMenu()));
            }
        }
    }
}
