package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.Island;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.ItemRegistry;
import com.foralands.model.game.items.Potion;
import com.foralands.model.menu.DeathMenu;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.model.menu.PauseMenu;
import com.foralands.states.DeathMenuState;
import com.foralands.states.InventoryState;
import com.foralands.states.PauseMenuState;

import java.io.IOException;

public abstract class GameController<T extends HeroEnvironment> extends Controller<T> {

    public GameController(T model) {
        super(model);
    }


    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT) {
            game.setState(new PauseMenuState(new PauseMenu(), game.getState()));
            return;
        }

        switch (action) {
            case UP -> moveHero(Hero.Direction.UP);
            case DOWN -> moveHero(Hero.Direction.DOWN);
            case LEFT -> moveHero(Hero.Direction.LEFT);
            case RIGHT -> moveHero(Hero.Direction.RIGHT);

            case HEAL -> consumePotion(ItemRegistry.POTION_HEALTH);
            case BUFF -> consumePotion(ItemRegistry.POTION_STRENGTH);

            case INVENTORY -> openInventory(game);
            case SHOP -> openShop(game);
            case TOGGLE_QUESTS -> {
                if (getModel() instanceof Island) {
                    getModel().toggleQuests();
                } else if (getModel() instanceof Dungeon) {
                    getModel().toggleQuests();
                }
            }

            case ATTACK -> {
                getModel().getHero().triggerAttack();
                handleAttack(game);
            }
        }

        if (getModel().getHero().getHealth() <= 0) {
            game.setState(new DeathMenuState(new DeathMenu()));
        }

        onStep(game, action, time);
    }

    protected abstract void handleAttack(Game game);

    protected void onStep(Game game, GUI.ACTION action, long time) throws IOException {}

    protected void openShop(Game game) {}

    protected void moveHero(Hero.Direction direction) {
        Hero hero = getModel().getHero();
        Position next = switch (direction) {
            case UP -> hero.getPosition().getUp();
            case DOWN -> hero.getPosition().getDown();
            case LEFT -> hero.getPosition().getLeft();
            case RIGHT -> hero.getPosition().getRight();
        };

        if (getModel().isWalkable(next)) {
            hero.setPosition(next);
        }

        hero.setDirection(direction);
    }

    private void consumePotion(String potionName) {
        Hero hero = getModel().getHero();
        if (hero.getInventory().hasItem(potionName)) {
            Item item = hero.getInventory().getItem(potionName);
            if (item instanceof Potion) {
                ((Potion) item).use(hero);
                hero.getInventory().removeItem(potionName, 1);
            }
        }
    }

    private void openInventory(Game game) {
        InventoryMenu menuModel = new InventoryMenu(getModel().getHero().getInventory());
        game.setState(new InventoryState(menuModel, game.getState()));
    }
}