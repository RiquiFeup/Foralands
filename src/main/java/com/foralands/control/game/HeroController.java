package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.dungeon.DungeonLoader;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Lootable;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.events.DungeonEnteredEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import com.foralands.model.menu.ShopMenu;
import com.foralands.model.menu.WinMenu;
import com.foralands.states.DungeonState;
import com.foralands.states.IslandState;
import com.foralands.states.ShopState;
import com.foralands.states.WinMenuState;

import java.io.IOException;

public class HeroController extends GameController<Island> {

    public HeroController(Island island) {
        super(island);
    }

    @Override
    protected void onStep(Game game, GUI.ACTION action, long time) {
        checkWinTrigger(game);
    }

    @Override
    protected void openShop(Game game) {
        Inventory playerInventory = getModel().getHero().getInventory();
        QuestManager heroQuests = getModel().getHero().getQuestManager();
        ShopMenu menuModel = new ShopMenu(playerInventory, heroQuests);

        if (game.getState() instanceof IslandState currentState) {
            game.setState(new ShopState(menuModel, currentState));
        }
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
        Position targetInfo = getTargetPosition(hero);
        var destructible = getModel().getDestructible(targetInfo);

        if (destructible != null) {
            int finalDamage = hero.getDamage(destructible);
            destructible.decreaseHealth(finalDamage);

            if (destructible.isDestroyed()) {
                getModel().removeDestructible(destructible);
                if (destructible instanceof Lootable) {
                    Item loot = ((Lootable) destructible).getLoot();
                    if (loot != null) {
                        hero.getInventory().add(loot);
                        hero.getQuestManager().notify(new ItemCollectedEvent(
                                loot.getName(),
                                hero.getInventory().ResourceQuantity(loot.getName())));
                    }
                }
            }
        }
    }

    private void enterDungeon(Game game) {
        try {
            getModel().getHero().getQuestManager().notify(new DungeonEnteredEvent());
            DungeonLoader loader = new DungeonLoader();
            Dungeon dungeon = loader.loadRandomDungeon(getModel().getHero());
            game.setState(new DungeonState(dungeon));
        } catch (IOException e) {
            System.err.println("Error loading dungeon: " + e.getMessage());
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
        Position heroPos = getModel().getHero().getPosition();
        Position boatPos = getModel().getBoat().getPosition();
        return heroPos.getUp().equals(boatPos) || heroPos.getDown().equals(boatPos)
                || heroPos.getLeft().equals(boatPos) || heroPos.getRight().equals(boatPos);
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