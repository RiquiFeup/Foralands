package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Hero;

public class HeroViewer implements ElementViewer<Hero> {

    @Override
    public void drawElement(Hero hero, GUI gui) {
        switch (hero.getDirection()) {
            case UP:
                gui.drawText(hero.getPosition(), "▲", "#FFFFFF", "#D2B48C");
                break;
            case DOWN:
                gui.drawText(hero.getPosition(), "▼", "#FFFFFF", "#D2B48C");
                break;
            case LEFT:
                gui.drawText(hero.getPosition(), "◀", "#FFFFFF", "#D2B48C");
                break;
            case RIGHT:
                gui.drawText(hero.getPosition(), "▶", "#FFFFFF", "#D2B48C");
                break;
        }
    }
}
