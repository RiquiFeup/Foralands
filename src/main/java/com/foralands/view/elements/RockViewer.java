package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Rock;

public class RockViewer implements ElementViewer<Rock> {

    private static final int SPRITE_SIZE = 8;

    @Override
    public void drawElement(Rock rock, GUI gui) {
        gui.drawText(rock.getPosition(), "●", "#888888", "#D2B48C");
    }

    public void drawSpriteElement(Rock rock, GUI gui, Position offset) {
        Position screenPos = new Position(
                offset.getX() + rock.getPosition().getX() * SPRITE_SIZE,
                offset.getY() + rock.getPosition().getY() * SPRITE_SIZE);
        gui.drawSprite(screenPos, "resources/island/rock/house_white_blue.png");
    }
}