package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Boat;

public class BoatViewer implements ElementViewer<Boat> {

    private static final String DEFAULT_BACKGROUND = "#D2B48C";

    @Override
    public void drawElement(Boat boat, GUI gui) {
        drawElement(boat, gui, new Position(0, 0), DEFAULT_BACKGROUND);
    }

    public void drawElement(Boat boat, GUI gui, Position offset) {
        drawElement(boat, gui, offset, DEFAULT_BACKGROUND);
    }

    public void drawElement(Boat boat, GUI gui, Position offset, String backgroundColor) {
        Position screenPos = new Position(
                boat.getPosition().getX() + offset.getX(),
                boat.getPosition().getY() + offset.getY());

        gui.drawText(screenPos, "◉", "#7700ff", backgroundColor);
    }
}