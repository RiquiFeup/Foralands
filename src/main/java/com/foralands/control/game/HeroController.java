package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.items.Axe;
import com.foralands.model.game.items.Sword;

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
        if (action == GUI.ACTION.ATTACK)
            attack();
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
            int finalDamage = calculateDamage(hero, destructible);

            destructible.decreaseHealth(finalDamage);
            if (destructible.isDestroyed()) {
                getModel().removeDestructible(destructible);
            }
        }
    }


    private int calculateDamage(Hero hero, Object target) {

        int damage = hero.getDamage();

        var equipped = hero.getEquipped();

        if (target instanceof Tree) {
            if (equipped instanceof Axe) {
                damage *= 3;
            } else {
                damage = 1;
            }
        }
        return damage;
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