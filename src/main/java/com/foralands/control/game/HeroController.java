package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.dungeon.DungeonLoader;
import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Interactable;
import com.foralands.model.game.quests.events.DungeonEnteredEvent;
import com.foralands.model.game.services.CombatService;
import com.foralands.model.menu.ShopMenu;
import com.foralands.model.menu.WinMenu;
import com.foralands.states.DungeonState;
import com.foralands.states.ShopState;
import com.foralands.states.WinMenuState;

import java.io.IOException;

public class HeroController extends GameController<Island> {

    private final CombatService combatService;

    public HeroController(Island island) {
        super(island);
        this.combatService = new CombatService();
    }

    @Override
    protected void onStep(Game game, GUI.ACTION action, long time) {
        checkWinTrigger(game);
    }

    @Override
    protected void openShop(Game game) {
        ShopMenu menuModel = new ShopMenu(getModel().getHero().getInventory(), getModel().getHero().getQuestManager());
        game.setState(new ShopState(menuModel, game.getState()));
    }

    @Override
    protected void handleAttack(Game game) {
        if (isNextToBoat() && getModel().getHero().getQuestManager().isQuestCompleted("Armed2")
                && !getModel().getHero().getQuestManager().isQuestCompleted("Limpeza Profunda")) {
            enterDungeon(game);
        } else {
            attackDestructibles(game);
        }
    }

    private void attackDestructibles(Game game) {
        Hero hero = getModel().getHero();
        Position targetPos = getTargetPosition(hero);

        Destructible target = getModel().getDestructible(targetPos);
        if (target == null) target = getModel().getDestructible(targetPos.getDown());

        if (target != null) {
            boolean destroyed = combatService.executeAttack(hero, target);
            if (destroyed) {
                getModel().removeDestructible(target);
            }
        }
    }

    private void enterDungeon(Game game) {
        try {
            getModel().getHero().getQuestManager().notify(new DungeonEnteredEvent());
            DungeonLoader loader = new DungeonLoader();
            game.setState(new DungeonState(loader.loadRandomDungeon(getModel().getHero())));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void checkWinTrigger(Game game) {
        if (getModel().getHero().getQuestManager().isQuestCompleted("Heavy armement")) {
            long elapsedMillis = System.currentTimeMillis() - getModel().getHero().getGameStartTime();
            game.setState(new WinMenuState(new WinMenu(elapsedMillis)));
        }
    }

    private boolean isNextToBoat() {
        Position hero = getModel().getHero().getPosition();
        Position boatHead = getModel().getBoat().getPosition(); // Topo

        int diffX = Math.abs(hero.getX() - boatHead.getX());
        int diffY = hero.getY() - boatHead.getY();

        boolean xClose = diffX <= 1;
        boolean yClose = diffY >= -1 && diffY <= 2;

        return xClose && yClose && (Math.abs(diffX) + Math.abs(diffY) <= 3);
    }

    private Position getTargetPosition(Hero hero) {
        return switch (hero.getDirection()) {
            case UP -> hero.getPosition().getUp();
            case RIGHT -> hero.getPosition().getRight();
            case DOWN -> hero.getPosition().getDown();
            case LEFT -> hero.getPosition().getLeft();
        };
    }
}