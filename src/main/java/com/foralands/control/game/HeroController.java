package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;

public class HeroController extends Controller<Island> {

    public HeroController(Island island) {
        super(island);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        // Update step() to call our new local methods
        if (action == GUI.ACTION.UP) moveUp();
        if (action == GUI.ACTION.RIGHT) moveRight();
        if (action == GUI.ACTION.DOWN) moveDown();
        if (action == GUI.ACTION.LEFT) moveLeft();
    }

    private void tryMove(Position next) {
        if (getModel().isEmpty(next)) {
            getModel().getHero().setPosition(next);
        }
    }

    private void moveUp() {
        tryMove(getModel().getHero().getPosition().getUp());
    }

    private void moveRight() {
        tryMove(getModel().getHero().getPosition().getRight());
    }

    private void moveDown() {
        tryMove(getModel().getHero().getPosition().getDown());
    }

    private void moveLeft() {
        tryMove(getModel().getHero().getPosition().getLeft());
    }

}