package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public class HeroViewer implements ElementViewer<Hero> {

    private static final int SPRITE_SIZE = 8;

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
                hero.getPosition().getY() + offset.getY());

        gui.drawText(screenPos, getHeroSymbol(hero.getDirection()), "#FFFFFF", backgroundColor);

        if (hero.isAttacking() && allowWeapon) {
            drawWeapon(hero, gui, backgroundColor, offset);
        }
    }


    public void drawSpriteElement(Hero hero, GUI gui, String environment, Position offset, boolean allowWeapon) {
        String basePath = "resources/" + environment + "/hero/player_";

        String spritePath = basePath + hero.getDirection().name().toLowerCase() + ".png";

        Position screenPos = new Position(
                offset.getX() + hero.getPosition().getX() * SPRITE_SIZE,
                offset.getY() + hero.getPosition().getY() * SPRITE_SIZE);

        gui.drawSprite(screenPos, spritePath);

        if (hero.isAttacking() && allowWeapon) {
            drawSpriteWeapon(hero, gui, offset);
        }
    }

    private void drawSpriteWeapon(Hero hero, GUI gui, Position offset) {
        Position attackPos = getAttackPosition(hero);
        Position screenPos = new Position(
                offset.getX() + attackPos.getX() * SPRITE_SIZE,
                offset.getY() + attackPos.getY() * SPRITE_SIZE);

        int slashSize = 4;
        String slashColor = "#FFD700";

        switch (hero.getDirection()) {
            case UP, DOWN:
                gui.drawRectangle(
                        new Position(screenPos.getX() + 6, screenPos.getY() + 6),
                        slashSize, 2, slashColor, ' ');
                break;
            case LEFT, RIGHT:
                gui.drawRectangle(
                        new Position(screenPos.getX() + 6, screenPos.getY() + 6),
                        2, slashSize, slashColor, ' ');
                break;
        }
    }

    private void drawWeapon(Hero hero, GUI gui, String backgroundColor, Position offset) {
        Position logicAttackPos = getAttackPosition(hero);

        Position screenAttackPos = new Position(
                logicAttackPos.getX() + offset.getX(),
                logicAttackPos.getY() + offset.getY());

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