package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.dungeon.DungeonLoader;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.generation.RockGenerator;
import com.foralands.model.game.generation.TreeGenerator;
import com.foralands.model.game.generation.WorldGenerator;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Potion;
import com.foralands.model.game.quests.events.ChestOpenedEvent;
import com.foralands.model.game.quests.events.DungeonClearedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import com.foralands.model.menu.DeathMenu;
import com.foralands.model.menu.PauseMenu;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.states.*;

import java.io.IOException;
import java.util.List;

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
            case ATTACK -> {
                getModel().getHero().triggerAttack();
                if (isNextToBoat() && canUsePortal()) {
                    BackToIsland(game);
                    return;
                } else {
                    attack(game);
                }
            }
            case HEAL -> consumePotion("Health Potion");
            case BUFF -> consumePotion("Strength Potion");
            case INVENTORY -> openInventory(game);
            case TOGGLE_QUESTS -> getModel().toggleQuests();
        }

        if (getModel().getHero().getHealth() <= 0) {
            game.setState(new DeathMenuState(new DeathMenu()));
        }
    }

    private void attack(Game game) {
        Hero hero = getModel().getHero();

        Position targetPos = switch (hero.getDirection()) {
            case UP -> hero.getPosition().getUp();
            case RIGHT -> hero.getPosition().getRight();
            case DOWN -> hero.getPosition().getDown();
            case LEFT -> hero.getPosition().getLeft();
        };

        Monster monster = getModel().getMonsterAt(targetPos);

        if (monster != null) {
            int damage = hero.getDamage(monster);
            monster.decreaseHealth(damage);

            if (monster.getHealth() <= 0) {
                getModel().removeMonster(monster);
                if (getModel().getMonsters().isEmpty()) {
                    hero.getQuestManager().notify(new DungeonClearedEvent());
                }
            }
            return;
        }

        Chest chest = getChestAt(targetPos);

        if (chest != null) {
            if (!getModel().getMonsters().isEmpty()) {
                return;
            }

            if (!chest.isOpened()) {
                Item loot = chest.open();
                hero.getQuestManager().notify(new ChestOpenedEvent());
                if (loot != null) {
                    hero.getInventory().add(loot);
                    hero.getQuestManager().notify(new ItemCollectedEvent(
                            loot.getName(),
                            hero.getInventory().ResourceQuantity(loot.getName())));
                }
            }
        }
    }

    private Chest getChestAt(Position pos) {
        for (Chest c : getModel().getChests()) {
            if (c.getPosition().equals(pos)) {
                return c;
            }
        }
        return null;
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

    private boolean isNextToBoat() {
        Position heroPos = getModel().getHero().getPosition();
        Position boatPos = getModel().getBoat().getPosition();

        return heroPos.getUp().equals(boatPos)
                || heroPos.getDown().equals(boatPos)
                || heroPos.getLeft().equals(boatPos)
                || heroPos.getRight().equals(boatPos);
    }

    private boolean canUsePortal() {
        if (!getModel().getMonsters().isEmpty()) {
            return false;
        }

        for (Chest chest : getModel().getChests()) {
            if (!chest.isOpened()) {
                return false;
            }
        }

        return true;
    }

    private void BackToIsland(Game game) {
        Hero sameHero = getModel().getHero();

        game.setState(new IslandState(new Island(100, 40, island -> {
            new TreeGenerator(50, 100).generate(island);
            new RockGenerator(20, 40).generate(island);
        }, sameHero)));
    }

    private void openInventory(Game game) {
        InventoryMenu menuModel = new InventoryMenu(getModel().getHero().getInventory());
        game.setState(new InventoryState(menuModel, game.getState()));
    }

    private void moveUp() {
        Hero hero = getModel().getHero();
        moveHero(hero, hero.getPosition().getUp(), Hero.Direction.UP);
    }

    private void moveDown() {
        Hero hero = getModel().getHero();
        moveHero(hero, hero.getPosition().getDown(), Hero.Direction.DOWN);
    }

    private void moveLeft() {
        Hero hero = getModel().getHero();
        moveHero(hero, hero.getPosition().getLeft(), Hero.Direction.LEFT);
    }

    private void moveRight() {
        Hero hero = getModel().getHero();
        moveHero(hero, hero.getPosition().getRight(), Hero.Direction.RIGHT);
    }

    private void moveHero(Hero hero, Position next, Hero.Direction direction) {
        if (getModel().isEmpty(next)) {
            hero.setPosition(next);
        }
        hero.setDirection(direction);
    }
}