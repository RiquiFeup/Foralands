package com.foralands.model.game.dungeon;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Portal;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Monster;

public class DungeonElementFactory {

    public static void createElement(char c, int x, int y, Dungeon dungeon) {
        switch (c) {
            case '#':
                dungeon.addWall(x, y);
                break;
            case '.':
                dungeon.addFloor(x, y);
                break;
            case 'H':
                dungeon.setHeroSpawn(x, y);
                dungeon.addFloor(x, y);
                break;
            case 'C': // Chest
                dungeon.addChest(new Chest(x, y));
                break;
            case 'M': // Monster
                dungeon.addMonster(new Monster(x, y, 3));
                dungeon.addFloor(x, y);
                break;
            case 'P': // Portal/Portal
                dungeon.addBoat(new Portal(new Position(x, y)));
                dungeon.addFloor(x, y);
                break;
            default:
                break;
        }
    }
}