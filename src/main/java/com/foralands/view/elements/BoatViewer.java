package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Boat;

public class BoatViewer implements ElementViewer<Boat> {

    @Override
    public void drawElement(Boat boat, GUI gui) {
        drawElement(boat, gui, new Position(0, 0));
    }

    public void drawElement(Boat boat, GUI gui, Position offset) {

        Position screenPos = new Position(
                boat.getPosition().getX() + offset.getX(),
                boat.getPosition().getY() + offset.getY()
        );

        gui.drawText(screenPos, "⛵", "#FF4500", "#D2B48C");
    }
}