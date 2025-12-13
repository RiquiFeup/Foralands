package com.foralands.model.game.dungeon;

import com.foralands.model.Position;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.elements.Hero;

import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import com.foralands.model.game.elements.Monster;

public class Dungeon implements HeroEnvironment {
    private final int width;
    private final int height;

    private final Hero hero;
    private final Set<Position> floorTiles = new HashSet<>();
    private final Set<Position> blockedTiles = new HashSet<>();
    private final Set<Position> chests = new HashSet<>();
    private final List<Monster> monsters = new ArrayList<>();

    public Dungeon(int width, int height) {
        this.width = width;
        this.height = height;

        this.hero = new Hero(width / 2, height / 2);
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public boolean isMonsterAt(Position p) {
        for (Monster m : monsters) {
            if (m.getPosition().equals(p)) {
                return true;
            }
        }
        return false;
    }

    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    @Override
    public Hero getHero() {
        return hero;
    }

    public boolean getFloorTiles(Position position) {
        return floorTiles.contains(position);
    }

    public boolean getBlockedTiles(Position position) {
        return blockedTiles.contains(position);
    }

    public boolean getChests(Position position) {
        return chests.contains(position);
    }

    public void addFloor(int x, int y) {
        floorTiles.add(new Position(x, y));
    }

    public void addWall(int x, int y) {
        Position p = new Position(x, y);
        blockedTiles.add(p);
    }

    public void addChest(int x, int y) {
        Position p = new Position(x, y);
        floorTiles.add(p);
        chests.add(p);
    }

    @Override
    public boolean isEmpty(Position pos) {
        int x = pos.getX(), y = pos.getY();

        if (x < 0 || x >= width || y < 0 || y >= height)
            return false;

        if (!floorTiles.contains(pos))
            return false;

        if (blockedTiles.contains(pos))
            return false;

        if (chests.contains(pos))
            return false;

        return true;
    }

    public void setHeroSpawn(int x, int y) {
        hero.setPosition(new Position(x, y));
        floorTiles.add(hero.getPosition());
    }

}
