package com.foralands.model.game.generation;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Tree;

public class TreeGenerator extends RandomSpawningGenerator {
    public TreeGenerator(int minTrees, int maxTrees) {
        super(minTrees, maxTrees);
    }

    @Override
    protected Destructible createElement(int x, int y) {
        return new Tree(x, y);
    }
}