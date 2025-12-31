package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Monster;

public class MonsterViewer implements ElementViewer<Monster> {

    private static final int SPRITE_SIZE = 8;

    @Override
    public void drawElement(Monster monster, GUI gui) {
        drawElement(monster, gui, "#000000");
    }

    public void drawElement(Monster monster, GUI gui, String backgroundColor) {
        drawElement(monster, gui, backgroundColor, new Position(0, 0));
    }

    public void drawElement(Monster monster, GUI gui, String backgroundColor, Position offset) {
        Position screenPos = new Position(
                monster.getPosition().getX() + offset.getX(),
                monster.getPosition().getY() + offset.getY());

        gui.drawText(screenPos, "⚗", "#FF0000", backgroundColor);
    }

    public void drawSpriteElement(Monster monster, GUI gui, Position offset) {
        Position screenPos = new Position(
                offset.getX() + monster.getPosition().getX() * SPRITE_SIZE,
                offset.getY() + monster.getPosition().getY() * SPRITE_SIZE);
        gui.drawSprite(screenPos, "resources/dungeon/monster/orc_down.png");
    }
}