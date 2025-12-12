package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Boat;

public class BoatViewer implements ElementViewer<Boat>{

    @Override
    public void drawElement(Boat boat, GUI gui) {
        gui.drawText(boat.getPosition(), "⛵", "#FF4500", "#D2B48C");
    }
}
