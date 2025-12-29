package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Tree;

public class TreeViewer implements ElementViewer<Tree> {

    private static final int SPRITE_SIZE = 8;

    @Override
    public void drawElement(Tree tree, GUI gui) {
        gui.drawText(tree.getPosition(), "♣", "#128712", "#D2B48C");
    }

    public void drawSpriteElement(Tree tree, GUI gui, Position offset) {
        Position screenPos = new Position(
                offset.getX() + tree.getPosition().getX() * SPRITE_SIZE,
                offset.getY() + tree.getPosition().getY() * SPRITE_SIZE );
        gui.drawSprite(screenPos, "resources/island/tree/tree_pine_green.png");
    }
}