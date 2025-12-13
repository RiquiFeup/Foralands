package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Monster;

public class MonsterViewer implements ElementViewer<Monster> {

    @Override
    public void drawElement(Monster monster, GUI gui) {
        // Will be used if no background color is provided, generic fallback
        drawElement(monster, gui, "#6e6e6e");
    }

    public void drawElement(Monster monster, GUI gui, String backgroundColor) {
        gui.drawText(monster.getPosition(), "⚗", "#FF0000", backgroundColor);
    }
}
