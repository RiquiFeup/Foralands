package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Tree;

public class TreeViewer implements ElementViewer<Tree> {

    @Override
    public void drawElement(Tree tree, GUI gui) {
        gui.drawText(tree.getPosition(), "♣", "#128712", "#D2B48C");
    }
}
