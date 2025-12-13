package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Rock;

public class RockViewer implements ElementViewer<Rock> {

    @Override
    public void drawElement(Rock rock, GUI gui) {
        gui.drawText(rock.getPosition(), "●", "#888888", "#D2B48C");
    }
}