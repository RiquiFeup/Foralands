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
        drawElement(hero, gui, backgroundColor, true);
    }

    public void drawElement(Hero hero, GUI gui, String backgroundColor, boolean allowWeapon) {
        drawElement(hero, gui, backgroundColor, allowWeapon, new Position(0, 0));
    }

    public void drawElement(Hero hero, GUI gui, String backgroundColor, boolean allowWeapon, Position offset) {

        Position screenPos = new Position(
                hero.getPosition().getX() + offset.getX(),
                hero.getPosition().getY() + offset.getY()
        );

        gui.drawText(screenPos, getHeroSymbol(hero.getDirection()), "#FFFFFF", backgroundColor);

        if (hero.isAttacking() && allowWeapon) {
            drawWeapon(hero, gui, backgroundColor, offset);
        }
    }

    private void drawWeapon(Hero hero, GUI gui, String backgroundColor, Position offset) {
        Position logicAttackPos = getAttackPosition(hero);

        Position screenAttackPos = new Position(
                logicAttackPos.getX() + offset.getX(),
                logicAttackPos.getY() + offset.getY()
        );

        String weaponSymbol = getWeaponSymbol(hero.getDirection());
        String weaponColor = "#FF7F00";

        gui.drawText(screenAttackPos, weaponSymbol, weaponColor, backgroundColor);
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