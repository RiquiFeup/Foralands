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

    private void moveUp() {
        Position next = getModel().getHero().getPosition().getUp();
        getModel().getHero().setPosition(next);
    }

    private void moveRight() {
        Position next = getModel().getHero().getPosition().getRight();
        getModel().getHero().setPosition(next);
    }

    private void moveDown() {
        Position next = getModel().getHero().getPosition().getDown();
        getModel().getHero().setPosition(next);
    }

    private void moveLeft() {
        Position next = getModel().getHero().getPosition().getLeft();
        getModel().getHero().setPosition(next);
    }
}