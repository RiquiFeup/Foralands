package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Hero;

public class HeroViewer implements ElementViewer<Hero> {

    @Override
    public void drawElement(Hero hero, GUI gui) {
        gui.drawText(hero.getPosition(), "P", "#FFFFFF");
    }
}
