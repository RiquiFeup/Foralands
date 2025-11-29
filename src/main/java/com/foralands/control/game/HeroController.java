package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;

public class HeroController extends Controller<Island> {

    public HeroController(Island island) {
        super(island);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (action == GUI.ACTION.UP) getModel().getHero().moveUp();
        if (action == GUI.ACTION.RIGHT) getModel().getHero().moveRight();
        if (action == GUI.ACTION.DOWN) getModel().getHero().moveDown();
        if (action == GUI.ACTION.LEFT) getModel().getHero().moveLeft();
    }
}
