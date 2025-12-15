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
                    getModel().getWidth(),
                    QuestScope.DUNGEON);
        }
    }

    public void drawDungeon(Dungeon dungeon, GUI gui) {
        String backgroundColor = "#6e6e6e";

        drawVoidBackground(gui, dungeon.getWidth(), dungeon.getHeight());
        drawGround(dungeon, gui, backgroundColor);

        for (com.foralands.model.game.elements.Chest chest : dungeon.getChests()) {
            if (chest.isOpened()) {
                gui.drawText(chest.getPosition(), "C", "#FFD700", backgroundColor);
            } else {
                gui.drawText(chest.getPosition(), "▣", "#FFD700", backgroundColor);
            }
        }

        for (Monster monster : dungeon.getMonsters()) {
            monsterViewer.drawElement(monster, gui, backgroundColor);
        }

        Boat boat = dungeon.getBoat();
        if (boat != null) {
            boatViewer.drawElement(dungeon.getBoat(), gui);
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

        heroViewer.drawElement(hero, gui, backgroundColor, canDrawWeapon);
        hudViewer.draw(dungeon.getHero(), gui, "#202020", "#FFFFFF");
    }

    private void drawVoidBackground(GUI gui, int width, int height) {
        gui.drawRectangle(
                new Position(0, 0),
                width,
                height,
                "#202020",
                ' ');
    }

    private void drawGround(Dungeon dungeon, GUI gui, String backgroundColor) {
        for (int y = 0; y < dungeon.getHeight(); y++) {
            for (int x = 0; x < dungeon.getWidth(); x++) {

                Position p = new Position(x, y);

                if (dungeon.getBlockedTiles(p)) {
                    gui.drawText(p, "#", "#bfbfbf", backgroundColor);
                } else if (dungeon.getFloorTiles(p)) {
                    gui.drawText(p, " ", backgroundColor, backgroundColor);
                }
            }
        }
    }
}