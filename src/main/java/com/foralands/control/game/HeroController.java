package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Lootable;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.items.Axe;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Sword;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.states.GameState;
import com.foralands.states.InventoryState;

public class HeroController extends Controller<Island> {

    public HeroController(Island island) {
        super(island);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {

        if (action == GUI.ACTION.UP)
            moveUp();
        if (action == GUI.ACTION.RIGHT)
            moveRight();
        if (action == GUI.ACTION.DOWN)
            moveDown();
        if (action == GUI.ACTION.LEFT)
            moveLeft();
        if (action == GUI.ACTION.ATTACK)
            attack();
        if (action == GUI.ACTION.INVENTORY) {
            openInventory(game);
        }
    }

    private void openInventory(Game game) {

        InventoryMenu menuModel = new InventoryMenu(getModel().getHero().getInventory());

        if (game.getState() instanceof GameState currentState) {

            game.setState(new InventoryState(menuModel, currentState));
        }
    }

    private void attack() {
        Hero hero = getModel().getHero();
        Position targetInfo = hero.getPosition();

        targetInfo = switch (hero.getDirection()) {
            case UP -> targetInfo.getUp();
            case RIGHT -> targetInfo.getRight();
            case DOWN -> targetInfo.getDown();
            case LEFT -> targetInfo.getLeft();
        };

        var destructible = getModel().getDestructible(targetInfo);

        if (destructible != null) {
            int finalDamage = hero.getDamage(destructible);

            destructible.decreaseHealth(finalDamage);


            if (destructible.isDestroyed()) {
                getModel().removeDestructible(destructible);
                
                if (destructible instanceof Lootable) {
                    Item loot = ((Lootable) destructible).getLoot();

                    if (loot != null) {
                        System.out.println("DEBUG: Tentar adicionar " + loot.getName());

                        hero.getInventory().add(loot);
                    } else {
                        System.out.println("DEBUG: O getLoot() retornou null!");
                    }


                }
            }


        }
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