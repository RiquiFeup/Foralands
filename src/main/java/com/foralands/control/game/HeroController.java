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
        if (action == GUI.ACTION.UP)
            moveUp();
        if (action == GUI.ACTION.RIGHT)
            moveRight();
        if (action == GUI.ACTION.DOWN)
            moveDown();
        if (action == GUI.ACTION.LEFT)
            moveLeft();
    }

    private void moveHero(Position next) {
        if (getModel().isEmpty(next)) {
            getModel().getHero().setPosition(next);
        }
    }

    private void moveUp() {
        moveHero(getModel().getHero().getPosition().getUp());
        getModel().getHero().setDirection(Hero.Direction.UP);
    }

    private void moveRight() {
        moveHero(getModel().getHero().getPosition().getRight());
        getModel().getHero().setDirection(Hero.Direction.RIGHT);
    }

    private void moveDown() {
        moveHero(getModel().getHero().getPosition().getDown());
        getModel().getHero().setDirection(Hero.Direction.DOWN);
    }

    private void moveLeft() {
        moveHero(getModel().getHero().getPosition().getLeft());
        getModel().getHero().setDirection(Hero.Direction.LEFT);
    }

}