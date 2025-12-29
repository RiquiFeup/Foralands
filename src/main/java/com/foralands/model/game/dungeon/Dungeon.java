package com.foralands.model.game.dungeon;

import com.foralands.model.Position;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.elements.Boat;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class Dungeon implements HeroEnvironment {
    private final int width;
    private final int height;

    private Boat boat;
    private final Hero hero;
    private final Set<Position> floorTiles = new HashSet<>();
    private final Set<Position> blockedTiles = new HashSet<>();
    private final List<Chest> chests = new ArrayList<>();
    private final List<Monster> monsters = new ArrayList<>();
    private boolean questsVisible = true;

    public Dungeon(int width, int height, Hero hero) {
        this.width = width;
        this.height = height;
        this.hero = hero;
    }

    @Override
    public boolean isWalkable(Position headPosition) {
        Position feetPosition = headPosition.getDown();

        if (feetPosition.getX() < 0 || feetPosition.getX() >= width ||
                feetPosition.getY() < 0 || feetPosition.getY() >= height) {
            return false;
        }

        if (!floorTiles.contains(feetPosition)) return false;
        if (blockedTiles.contains(feetPosition)) return false;

        for (Chest c : chests) {
            if (c.getPosition().getDown().equals(feetPosition)) return false;
        }

        if (boat != null && boat.getPosition().getDown().equals(feetPosition)) return false;

        for (Monster m : monsters) {
            if (m.getPosition().equals(headPosition)) return false;
        }

        return true;
    }

    @Override
    public boolean isEmpty(Position pos) {
        if (pos.getX() < 0 || pos.getX() >= width || pos.getY() < 0 || pos.getY() >= height) return false;

        if (!floorTiles.contains(pos)) return false;
        if (blockedTiles.contains(pos)) return false;


        for (Chest c : chests) {
            if (c.getPosition().getDown().equals(pos)) return false;
        }


        for (Monster m : monsters) {
            if (m.getPosition().equals(pos)) return false;
        }

        if (boat != null && boat.getPosition().getDown().equals(pos)) return false;
        if (hero.getPosition().equals(pos)) return false;

        return true;
    }


    public List<Monster> getMonsters() { return monsters; }
    public boolean isMonsterAt(Position p) {
        for (Monster m : monsters) if (m.getPosition().equals(p)) return true;
        return false;
    }
    public boolean areQuestsVisible() { return questsVisible; }
    public void toggleQuests() { this.questsVisible = !this.questsVisible; }
    public List<Chest> getChests() { return chests; }
    public void addChest(Chest chest) {
        chests.add(chest);
        floorTiles.add(chest.getPosition());
    }
    public void addMonster(Monster monster) { monsters.add(monster); }
    public void removeMonster(Monster monster) { monsters.remove(monster); }
    public Monster getMonsterAt(Position p) {
        for (Monster m : monsters) if (m.getPosition().equals(p)) return m;
        return null;
    }
    public Boat getBoat() { return boat; }
    public void addBoat(Boat boat) {
        this.boat = boat;
        floorTiles.add(boat.getPosition());
    }
    public int getHeight() { return height; }
    public int getWidth() { return width; }
    @Override public Hero getHero() { return hero; }
    public boolean getFloorTiles(Position position) { return floorTiles.contains(position); }
    public boolean getBlockedTiles(Position position) { return blockedTiles.contains(position); }
    public boolean getChests(Position position) { return chests.contains(position); }
    public void addFloor(int x, int y) { floorTiles.add(new Position(x, y)); }
    public void addWall(int x, int y) { Position p = new Position(x, y); blockedTiles.add(p); }
    public void setHeroSpawn(int x, int y) {
        hero.setPosition(new Position(x, y));
        floorTiles.add(hero.getPosition());
    }
}