package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.menu.DeathMenu;
import com.foralands.model.menu.PauseMenu;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.states.DeathMenuState;
import com.foralands.states.InventoryState;
import com.foralands.states.PauseMenuState;

import java.io.IOException;

public class DungeonController extends Controller<Dungeon> {

    private final MonsterController monsterController;

    public DungeonController(Dungeon dungeon) {
        super(dungeon);
        this.monsterController = new MonsterController(dungeon);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT) {
            game.setState(new PauseMenuState(new PauseMenu(), game.getState()));
            return;
        }

        monsterController.step(game, action, time);

        switch (action) {
            case UP -> moveUp();
            case DOWN -> moveDown();
            case LEFT -> moveLeft();
            case RIGHT -> moveRight();
            case INVENTORY -> openInventory(game);
        }

        // check de morte do herói
        if (getModel().getHero().getHealth() <= 0) {
            game.setState(new DeathMenuState(new DeathMenu()));
        }
    }

    private void openInventory(Game game) {
        InventoryMenu menuModel = new InventoryMenu(getModel().getHero().getInventory());
        game.setState(new InventoryState(menuModel, game.getState()));
    }

    private void moveUp() {
        Hero hero = getModel().getHero();
        Position next = hero.getPosition().getUp();
        moveHero(hero, next, Hero.Direction.UP);
    }

    private void moveDown() {
        Hero hero = getModel().getHero();
        Position next = hero.getPosition().getDown();
        moveHero(hero, next, Hero.Direction.DOWN);
    }

    private void moveLeft() {
        Hero hero = getModel().getHero();
        Position next = hero.getPosition().getLeft();
        moveHero(hero, next, Hero.Direction.LEFT);
    }

    private void moveRight() {
        Hero hero = getModel().getHero();
        Position next = hero.getPosition().getRight();
        moveHero(hero, next, Hero.Direction.RIGHT);
    }

    private void moveHero(Hero hero, Position next, Hero.Direction direction) {
        // usa a lógica de colisão do Dungeon
        if (getModel().isEmpty(next)) {
            hero.setPosition(next);
        }
        hero.setDirection(direction);
    }
}
