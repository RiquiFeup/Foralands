package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Monster;

public class MonsterViewer {

    public void drawElement(Monster monster, GUI gui, String backgroundColor) {
        drawElement(monster, gui, backgroundColor, new Position(0,0));
    }

    public void drawElement(Monster monster, GUI gui, String backgroundColor, Position offset) {
        Position screenPos = new Position(
                monster.getPosition().getX() + offset.getX(),
                monster.getPosition().getY() + offset.getY()
        );

        gui.drawText(screenPos, "⚗", "#FF0000", backgroundColor);
    }
}


