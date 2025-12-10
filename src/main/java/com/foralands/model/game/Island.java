package com.foralands.model.game;

import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Destructible;

import com.foralands.model.Position;
import java.util.ArrayList;
import java.util.List;

public class Island {
    private final int width;
    private final int height;
    private final Hero hero;
    private final List<Tree> trees;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.trees = new ArrayList<>();
        this.hero = new Hero(width / 2, height / 2);
        for (int i = 0; i < (int) (Math.random() * (100 - 50 + 1)) + 50; i++) {
            trees.add(new Tree((int) (Math.random() * (width - 17 - 16 + 1)) + 16,
                    (int) (Math.random() * (height - 9 - 8 + 1)) + 8));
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

    public Hero getHero() {
        return hero;
    }

    public boolean isEmpty(Position position) {

        if (position.getX() < 16 || position.getX() >= width - 16 ||
                position.getY() < 8 || position.getY() >= height - 8) {
            return false;
        }

        for (Tree tree : trees) {
            if (tree.getPosition().equals(position)) {
                return false;
            }
        }

        return true;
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
