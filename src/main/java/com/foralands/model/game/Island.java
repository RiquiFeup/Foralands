package com.foralands.model.game;

import com.foralands.model.game.elements.Boat;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Destructible;

import com.foralands.model.Position;
import java.util.ArrayList;
import java.util.List;

public class Island implements HeroEnvironment{
    public static final int PADDING_X = 16;
    public static final int PADDING_Y = 8;
    private static final int MIN_TREES = 50;
    private static final int MAX_TREES = 100;

    private final int width;
    private final int height;
    private final Hero hero;
    private final List<Tree> trees;
    private final Boat boat;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.boat = new Boat(new Position(width-PADDING_X-3, PADDING_Y));
        this.trees = new ArrayList<>();
        this.hero = new Hero(width / 2, height / 2);
        for (int i = 0; i < (int) (Math.random() * (MAX_TREES - MIN_TREES + 1)) + MIN_TREES; i++) {
            trees.add(new Tree((int) (Math.random() * (width - 2 * PADDING_X)) + PADDING_X,
                    (int) (Math.random() * (height - 2 * PADDING_Y)) + PADDING_Y));
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Tree> getTrees() {
        return trees;
    }

    @Override
    public Hero getHero() {
        return hero;
    }

    public Boat getBoat() {
        return boat;
    }

    @Override
    public boolean isEmpty(Position position) {

        if (position.getX() < PADDING_X || position.getX() >= width - PADDING_X ||
                position.getY() < PADDING_Y || position.getY() >= height - PADDING_Y) {
            return false;
        }

        for (Tree tree : trees) {
            if (tree.getPosition().equals(position)) {
                return false;
            }
        }

        return !boat.getPosition().equals(position);
    }

    public Destructible getDestructible(Position position) {
        for (Tree tree : trees) {
            if (tree.getPosition().equals(position)) {
                return tree;
            }
        }
        return null;
    }

    public void removeDestructible(Destructible destructible) {
        if (destructible instanceof Tree) {
            trees.remove((Tree) destructible);
        }
    }
}
