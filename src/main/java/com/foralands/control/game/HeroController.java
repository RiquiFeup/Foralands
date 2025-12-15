package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Lootable;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Potion;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.events.DungeonEnteredEvent;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.model.menu.ShopMenu;
import com.foralands.model.menu.WinMenu;
import com.foralands.states.*;
import com.foralands.model.game.dungeon.DungeonLoader;
import com.foralands.model.game.quests.events.ItemCollectedEvent;

import java.io.IOException;

public class HeroController extends Controller<Island> {

    public HeroController(Island island) {
        super(island);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {

        if (action == GUI.ACTION.UP) moveUp();
        if (action == GUI.ACTION.RIGHT) moveRight();
        if (action == GUI.ACTION.DOWN) moveDown();
        if (action == GUI.ACTION.LEFT) moveLeft();

        if (action == GUI.ACTION.ATTACK) {
            getModel().getHero().triggerAttack();
            if (isNextToBoat() && getModel().getHero().getQuestManager().isQuestCompleted("Armed")) {
                enterDungeon(game);
                return;
            } else {
                attack(game);
            }

        }

        if (action == GUI.ACTION.INVENTORY) openInventory(game);
        if (action == GUI.ACTION.SHOP) openShop(game);
        if (action == GUI.ACTION.TOGGLE_QUESTS) {
            getModel().toggleQuests();
        }
        if (action == GUI.ACTION.HEAL) consumePotion("Health Potion");
        if (action == GUI.ACTION.BUFF) consumePotion("Strength Potion");

        checkWinTrigger(game);
    }
        

    private void consumePotion(String potionName) {
        Hero hero = getModel().getHero();
        if (hero.getInventory().hasItem(potionName)) {
            Item item = hero.getInventory().getItem(potionName);
            if (item instanceof Potion) {
                Potion potion = (Potion) item;
                potion.use(hero);
                hero.getInventory().removeItem(potionName, 1);
            }
        }
    }

    private void openShop(Game game) {
        Inventory playerInventory = getModel().getHero().getInventory();
        QuestManager heroQuests = getModel().getHero().getQuestManager();
        ShopMenu menuModel = new ShopMenu(playerInventory, heroQuests);

        if (game.getState() instanceof IslandState currentState) {
            game.setState(new ShopState(menuModel, currentState));
        }
    }

    private void openInventory(Game game) {
        InventoryMenu menuModel = new InventoryMenu(getModel().getHero().getInventory());
        if (game.getState() instanceof IslandState currentState) {
            game.setState(new InventoryState(menuModel, currentState));
        }
    }

    private void attack(Game game) {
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
                        hero.getInventory().add(loot);
                        hero.getQuestManager().notify(new ItemCollectedEvent(
                                loot.getName(),
                                hero.getInventory().ResourceQuantity(loot.getName())
                        ));
                    }
                }
            }

        }
    }

    private boolean isNextToBoat() {
        Position heroPos = getModel().getHero().getPosition();
        Position boatPos = getModel().getBoat().getPosition();

        return heroPos.getUp().equals(boatPos)
                || heroPos.getDown().equals(boatPos)
                || heroPos.getLeft().equals(boatPos)
                || heroPos.getRight().equals(boatPos);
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