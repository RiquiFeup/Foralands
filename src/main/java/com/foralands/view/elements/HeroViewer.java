package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.game.elements.Hero;

public class HeroViewer implements ElementViewer<Hero> {

    @Override
    public void drawElement(Hero hero, GUI gui) {
        drawElement(hero, gui, "#D2B48C");
    }

    public void drawElement(Hero hero, GUI gui, String backgroundColor) {
        switch (hero.getDirection()) {
            case UP:
                gui.drawText(hero.getPosition(), "▲", "#FFFFFF", backgroundColor);
                break;
            case DOWN:
                gui.drawText(hero.getPosition(), "▼", "#FFFFFF", backgroundColor);
                break;
            case LEFT:
                gui.drawText(hero.getPosition(), "◀", "#FFFFFF", backgroundColor);
                break;
            case RIGHT:
                gui.drawText(hero.getPosition(), "▶", "#FFFFFF", backgroundColor);
                break;
        }
    }
}
