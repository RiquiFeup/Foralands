package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Portal;

public class PortalViewer implements ElementViewer<Portal> {

    private static final int SPRITE_SIZE = 8;

    @Override
    public void drawElement(Portal portal, GUI gui) {
        drawElement(portal, gui, new Position(0, 0));
    }

    public void drawElement(Portal portal, GUI gui, Position offset) {

        Position screenPos = new Position(
                portal.getPosition().getX() + offset.getX(),
                portal.getPosition().getY() + offset.getY());

        gui.drawText(screenPos, "⛵", "#FF4500", "#D2B48C");
    }

    public void drawSpriteElement(Portal portal, GUI gui, Position offset) {
        Position screenPos = new Position(
                offset.getX() + portal.getPosition().getX() * SPRITE_SIZE,
                offset.getY() + portal.getPosition().getY() * SPRITE_SIZE);
        gui.drawSprite(screenPos, "resources/portal.png");
    }
}