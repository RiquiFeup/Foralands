package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.services.CombatService;

import java.io.IOException;

public class MonsterController extends Controller<Dungeon> {
    private long lastMovement = 0;
    private final CombatService combatService;

    public MonsterController(Dungeon dungeon) {
        super(dungeon);
        this.combatService = new CombatService();
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            for (Monster monster : getModel().getMonsters()) {
                moveMonster(monster);

                if (getModel().getHero().getPosition().equals(monster.getPosition())) {
                    combatService.executeAttack(monster, getModel().getHero());
                }
            }
            lastMovement = time;
        }
    }

    private void moveMonster(Monster monster) {
        Position monsterPos = monster.getPosition();
        Position heroPos = getModel().getHero().getPosition();

        int dx = monsterPos.getX() - heroPos.getX();
        int dy = monsterPos.getY() - heroPos.getY();

        if (dx != 0) {
            Position nextX = new Position(monsterPos.getX() + (dx > 0 ? -1 : 1), monsterPos.getY());
            if (getModel().isWalkable(nextX)) {
                monster.setPosition(nextX);
                return;
            }
        }

        if (dy != 0) {
            Position nextY = new Position(monsterPos.getX(), monsterPos.getY() + (dy > 0 ? -1 : 1));
            if (getModel().isWalkable(nextY)) {
                monster.setPosition(nextY);
            }
        }
    }
}