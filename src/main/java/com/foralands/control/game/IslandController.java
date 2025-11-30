package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.game.Island;

import java.io.IOException;

public class IslandController extends Controller<Island> {
    private final HeroController heroController;

    public IslandController(Island island) {
        super(island);

        this.heroController = new HeroController(island);
    }

    public IslandController(Island island, HeroController heroController) { super(island); this.heroController = heroController; }

    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT)
            game.setState(null);
        else {
            heroController.step(game, action, time);
        }
    }
}
