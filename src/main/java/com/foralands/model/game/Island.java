package com.foralands.model.game;

import com.foralands.model.game.elements.Boat;
import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Rock;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.generation.WorldGenerator;
import com.foralands.model.Position;

import java.util.ArrayList;
import java.util.List;

public class Island implements HeroEnvironment {
    public static final int PADDING_X = 2;
    public static final int PADDING_Y = 2;

    private final int width;
    private final int height;
    private final Hero hero;
    private final List<Destructible> destructibles;
    private final Boat boat;
    private boolean questsVisible = true;

    public Island(int width, int height, WorldGenerator generator) {
        this.width = width;
        this.height = height;
        this.boat = new Boat(new Position(width - PADDING_X - 3, PADDING_Y));
        this.destructibles = new ArrayList<>();
        this.hero = new Hero(width / 2, height / 2);

        generator.generate(this);
    }

    public Island(int width, int height, WorldGenerator generator, Hero existingHero) {
        this.width = width;
        this.height = height;
        this.boat = new Boat(new Position(width - PADDING_X - 3, PADDING_Y));
        this.destructibles = new ArrayList<>();
        this.hero = existingHero;
        generator.generate(this);
    }

    @Override
    public boolean isWalkable(Position headPosition) {
        Position feetPosition = headPosition.getDown();

        if (feetPosition.getX() < PADDING_X || feetPosition.getX() >= width - PADDING_X ||
                feetPosition.getY() < PADDING_Y || feetPosition.getY() >= height - PADDING_Y) {
            return false;
        }

        for (Destructible d : destructibles) {

            if (d instanceof Tree || d instanceof Rock) {
                if (d.getPosition().getDown().equals(feetPosition)) return false;
            } else {
                if (d.getPosition().equals(feetPosition)) return false;
            }
        }

        if (boat.getPosition().getDown().equals(feetPosition)) return false;


        if (hero.getPosition().equals(headPosition)) return false;

        for (Destructible d : destructibles) {
            if (d instanceof Monster) {
                if (d.getPosition().equals(headPosition)) return false;
            }
        }

        return true;
    }

    @Override
    public boolean isEmpty(Position position) {
        if (position.getX() < PADDING_X || position.getX() >= width - PADDING_X ||
                position.getY() < PADDING_Y || position.getY() >= height - PADDING_Y) {
            return false;
        }

        for (Destructible d : destructibles) {
            if (d instanceof Tree || d instanceof Rock) {
                if (d.getPosition().getDown().equals(position)) return false;
            } else {
                if (d.getPosition().equals(position)) return false;
            }
        }

        if (hero.getPosition().equals(position)) return false;

        return !boat.getPosition().getDown().equals(position);
    }

    public boolean areQuestsVisible() { return questsVisible; }
    public void toggleQuests() { this.questsVisible = !this.questsVisible; }
    public void evolve(WorldGenerator generator) { generator.generate(this); }
    public void addDestructible(Destructible d) { this.destructibles.add(d); }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public List<Destructible> getDestructibles() { return destructibles; }
    @Override public Hero getHero() { return hero; }
    public Boat getBoat() { return boat; }

    public Destructible getDestructible(Position position) {
        for (Destructible d : destructibles) {
            if (d.getPosition().equals(position)) return d;
        }
        return null;
    }
    public void removeDestructible(Destructible destructible) { destructibles.remove(destructible); }
}