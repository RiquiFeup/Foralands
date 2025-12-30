package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.*;
import com.foralands.model.game.generation.RockGenerator;
import com.foralands.model.game.generation.TreeGenerator;
import com.foralands.model.game.Island;
import com.foralands.model.game.quests.CollectorQuest;
import com.foralands.model.game.quests.Quest;
import com.foralands.model.game.quests.events.DungeonClearedEvent;
import com.foralands.model.game.services.CombatService;
import com.foralands.states.IslandState;

import java.io.IOException;

public class DungeonController extends GameController<Dungeon> {

    private final MonsterController monsterController;
    private final CombatService combatService;

    public DungeonController(Dungeon dungeon) {
        super(dungeon);
        this.monsterController = new MonsterController(dungeon);
        this.combatService = new CombatService();

        for (Quest q : dungeon.getHero().getQuestManager().getQuests()) {
            if (q instanceof CollectorQuest) {
                ((CollectorQuest) q).setTargetCount(dungeon.getChests().size());
            }
        }
    }

    @Override
    protected void onStep(Game game, GUI.ACTION action, long time) throws IOException {
        monsterController.step(game, action, time);

        if ((action == GUI.ACTION.SELECT || action == GUI.ACTION.ATTACK) && isNextToBoat()) {

            boolean monstrosMortos = getModel().getHero().getQuestManager().isQuestCompleted("Dungeon Cleared");
            boolean bausAbertos = getModel().getHero().getQuestManager().isQuestCompleted("Treasure Hunter");

            if (monstrosMortos) {
                if (bausAbertos) {
                    BackToIsland(game);
                }
            }
        }
    }

    @Override
    protected void handleAttack(Game game) {
        Hero hero = getModel().getHero();
        Position targetPos = getTargetPosition(hero);

        Interactable target = getInteractableAt(targetPos);
        if (target == null) target = getInteractableAt(targetPos.getDown());

        if (target != null) {
            if (target instanceof Destructible) {
                boolean destroyed = combatService.executeAttack(hero, (Destructible) target);
                if (destroyed) removeEntity((Destructible) target);
            }
            else {
                if (target instanceof Chest) {
                    if (!getModel().getHero().getQuestManager().isQuestCompleted("Dungeon Cleared")) {
                        return;
                    }
                }

                boolean success = target.interact(hero);
                if (success && target instanceof Chest) {
                    getModel().removeChest((Chest) target);
                }
            }
        }
    }

    private Interactable getInteractableAt(Position pos) {
        Monster m = getModel().getMonsterAt(pos);
        if (m != null) return m;

        for (Chest c : getModel().getChests()) {
            if (c.getPosition().equals(pos)) return c;
        }
        return null;
    }

    private void removeEntity(Destructible d) {
        if (d instanceof Monster) {
            getModel().removeMonster((Monster) d);

            if (getModel().getMonsters().isEmpty()) {
                getModel().getHero().getQuestManager().notify(new DungeonClearedEvent());
            }
        }
    }

    private void BackToIsland(Game game) {
        Hero existingHero = getModel().getHero();
        existingHero.setPosition(new Position(10, 6));

        game.setState(new IslandState(new Island(20, 12, island -> {
            new TreeGenerator(20, 30).generate(island);
            new RockGenerator(20, 35).generate(island);
        }, existingHero)));
    }

    private boolean isNextToBoat() {
        Position hero = getModel().getHero().getPosition();
        Portal portal = getModel().getBoat();
        if (portal == null) return false;

        Position boatHead = portal.getPosition();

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