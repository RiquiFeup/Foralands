package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.generation.RockGenerator;
import com.foralands.model.game.generation.TreeGenerator;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.quests.CollectorQuest;
import com.foralands.model.game.quests.Quest;
import com.foralands.model.game.quests.events.DungeonClearedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import com.foralands.states.IslandState;

import java.io.IOException;

public class DungeonController extends GameController<Dungeon> {

    private final MonsterController monsterController;

    public DungeonController(Dungeon dungeon) {
        super(dungeon);
        this.monsterController = new MonsterController(dungeon);

        for (Quest q : dungeon.getHero().getQuestManager().getQuests()) {
            if (q instanceof CollectorQuest) {
                ((CollectorQuest) q).setTargetCount(dungeon.getChests().size());
            }
        }
    }

    @Override
    protected void onStep(Game game, GUI.ACTION action, long time) throws IOException {
        monsterController.step(game, action, time);
    }

    @Override
    protected void handleAttack(Game game) {
        if (isNextToBoat() && getModel().getMonsters().isEmpty()) {
            BackToIsland(game);
        } else {
            attackMonstersAndChests(game);
        }
    }

    private void attackMonstersAndChests(Game game) {
        Hero hero = getModel().getHero();
        Position targetPos = getTargetPosition(hero);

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
            if (!getModel().getMonsters().isEmpty()) return;

            if (!chest.isOpened()) {
                Item loot = chest.open();
                if (loot != null) {
                    hero.getInventory().add(loot);
                    hero.getQuestManager().notify(new ItemCollectedEvent(
                            loot.getName(),
                            hero.getInventory().ResourceQuantity(loot.getName())));
                    hero.getQuestManager().notify(new com.foralands.model.game.quests.events.ChestOpenedEvent());
                }
            }
        }
    }

    private void BackToIsland(Game game) {
        Hero existingHero = getModel().getHero();
        existingHero.setPosition(new Position(10, 6));

        game.setState(new IslandState(new Island(20, 12, island -> {
            new TreeGenerator(40, 60).generate(island);
            new RockGenerator(40, 55).generate(island);
        }, existingHero)));
    }

    private boolean isNextToBoat() {
        Position heroPos = getModel().getHero().getPosition();
        Position boatPos = getModel().getBoat().getPosition();
        return heroPos.getUp().equals(boatPos) || heroPos.getDown().equals(boatPos)
                || heroPos.getLeft().equals(boatPos) || heroPos.getRight().equals(boatPos);
    }

    private Chest getChestAt(Position pos) {
        for (Chest c : getModel().getChests()) {
            if (c.getPosition().equals(pos)) return c;
        }
        return null;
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