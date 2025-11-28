package com.foralands.model.game;

import com.foralands.model.game.elements.Tree;
import com.foralands.model.Position;
import java.util.ArrayList;
import java.util.List;


public class Island {
    private final int width;
    private final int height;
    private final List<Tree> trees;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.trees = new ArrayList<>();
        this.trees.add(new Tree(5, 5));
        this.trees.add(new Tree(15, 15));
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

    public boolean isEmpty(Position position) {

        if (position.getX() < 0 || position.getX() >= width ||
                position.getY() < 0 || position.getY() >= height) {
            return false;
        }

        for (Tree tree : trees) {
            if (tree.getPosition().equals(position)) {
                return false;
            }
        }

        return true; 
    }
}
