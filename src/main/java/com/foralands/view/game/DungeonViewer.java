package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Boat;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.Viewer;
import com.foralands.view.elements.BoatViewer;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.MonsterViewer;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Hero;

public class DungeonViewer extends Viewer<Dungeon> {

    private final BoatViewer boatViewer = new BoatViewer();
    private final HeroViewer heroViewer = new HeroViewer();
    private final MonsterViewer monsterViewer = new MonsterViewer();
    private final HUDViewer hudViewer = new HUDViewer();
    private final QuestViewer questViewer = new QuestViewer();

    public DungeonViewer(Dungeon dungeon) {
        super(dungeon);
    }

    @Override
    public void drawElements(GUI gui) {
        drawDungeon(getModel(), gui);

        if (getModel().areQuestsVisible()) {
            questViewer.draw(
                    gui,
                    getModel().getHero().getQuestManager(),
                    gui.getWidth(),
                    QuestScope.DUNGEON);
        }
    }

    public void drawDungeon(Dungeon dungeon, GUI gui) {
        String backgroundColor = "#6e6e6e";

        int offsetX = (gui.getWidth() - dungeon.getWidth()) / 2;
        int offsetY = (gui.getHeight() - dungeon.getHeight()) / 2;

        Position offset = new Position(offsetX, offsetY);

        drawVoidBackground(gui, gui.getWidth(), gui.getHeight() - 1);

        drawGround(dungeon, gui, backgroundColor, offset);

        for (com.foralands.model.game.elements.Chest chest : dungeon.getChests()) {
            Position screenPos = new Position(
                    chest.getPosition().getX() + offsetX,
                    chest.getPosition().getY() + offsetY);

            if (chest.isOpened()) {
                gui.drawText(screenPos, "C", "#FFD700", backgroundColor);
            } else {
                gui.drawText(screenPos, "▣", "#FFD700", backgroundColor);
            }
        }

        for (Monster monster : dungeon.getMonsters()) {
            monsterViewer.drawElement(monster, gui, backgroundColor, offset);
        }

        if (dungeon.getBoat() != null) {
            boatViewer.drawElement(dungeon.getBoat(), gui, offset);
        }

        Hero hero = dungeon.getHero();
        Position attackPos = hero.getPosition();
        switch (hero.getDirection()) {
            case UP:
                attackPos = attackPos.getUp();
                break;
            case DOWN:
                attackPos = attackPos.getDown();
                break;
            case LEFT:
                attackPos = attackPos.getLeft();
                break;
            case RIGHT:
                attackPos = attackPos.getRight();
                break;
        }

        boolean canDrawWeapon = dungeon.getFloorTiles(attackPos);

        heroViewer.drawElement(hero, gui, backgroundColor, canDrawWeapon, offset);

        hudViewer.draw(dungeon.getHero(), gui, "#202020", "#FFFFFF");
    }

    private void drawVoidBackground(GUI gui, int width, int height) {
        gui.drawRectangle(new Position(0, 0), width, height, "#202020", ' ');
    }

    private void drawGround(Dungeon dungeon, GUI gui, String backgroundColor, Position offset) {
        for (int y = 0; y < dungeon.getHeight(); y++) {
            for (int x = 0; x < dungeon.getWidth(); x++) {

                Position logicPos = new Position(x, y);

                Position screenPos = new Position(x + offset.getX(), y + offset.getY());

                if (dungeon.getBlockedTiles(logicPos)) {
                    gui.drawText(screenPos, "#", "#bfbfbf", backgroundColor);
                } else if (dungeon.getFloorTiles(logicPos)) {
                    gui.drawText(screenPos, " ", backgroundColor, backgroundColor);
                }
            }
        }
    }
}