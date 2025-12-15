package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public class HeroViewer implements ElementViewer<Hero> {

    @Override
    public void drawElement(Hero hero, GUI gui) {
        drawElement(hero, gui, "#D2B48C", true);
    }

    public void drawElement(Hero hero, GUI gui, String backgroundColor) {
        drawElement(hero, gui, backgroundColor, "#FFFFFF", true);
    }

    public void drawElement(Hero hero, GUI gui, String backgroundColor, boolean allowWeapon) {
        drawElement(hero, gui, backgroundColor, "#FFFFFF", allowWeapon);
    }

    public void drawElement(Hero hero, GUI gui, String backgroundColor, String heroColor, boolean allowWeapon) {
        gui.drawText(hero.getPosition(), getHeroSymbol(hero.getDirection()), heroColor, backgroundColor);

        if (hero.isAttacking() && allowWeapon) {
            drawWeapon(hero, gui, backgroundColor);
        }
    }

    private void drawWeapon(Hero hero, GUI gui, String backgroundColor) {
        Position attackPos = getAttackPosition(hero);
        String weaponSymbol = getWeaponSymbol(hero.getDirection());
        String weaponColor = "#FF7F00";

        gui.drawText(attackPos, weaponSymbol, weaponColor, backgroundColor);
    }

    private Position getAttackPosition(Hero hero) {
        Position pos = hero.getPosition();
        return switch (hero.getDirection()) {
            case UP -> pos.getUp();
            case DOWN -> pos.getDown();
            case LEFT -> pos.getLeft();
            case RIGHT -> pos.getRight();
        };
    }

    private String getWeaponSymbol(Hero.Direction direction) {
        return switch (direction) {
            case UP, DOWN -> "|";
            case LEFT, RIGHT -> "-";
        };
    }

    private String getHeroSymbol(Hero.Direction direction) {
        return switch (direction) {
            case UP -> "▲";
            case DOWN -> "▼";
            case LEFT -> "◀";
            case RIGHT -> "▶";
        };
    }
}