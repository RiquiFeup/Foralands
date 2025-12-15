package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Rock;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.Viewer;
import com.foralands.view.elements.BoatViewer;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.RockViewer;
import com.foralands.view.elements.TreeViewer;

public class IslandViewer extends Viewer<Island> {

    private final HeroViewer heroViewer = new HeroViewer();
    private final TreeViewer treeViewer = new TreeViewer();
    private final RockViewer rockViewer = new RockViewer();
    private final BoatViewer boatViewer = new BoatViewer();
    private final HUDViewer hudViewer = new HUDViewer();
    private final QuestViewer questViewer = new QuestViewer();

    public IslandViewer(Island island) {
        super(island);
    }

    @Override
    public void drawElements(GUI gui) {
        drawIsland(getModel(), gui);
    }

    public void drawIsland(Island island, GUI gui) {
        drawWater(gui, island.getWidth(), island.getHeight());
        drawBackground(island, gui);
        Hero hero = island.getHero();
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

        boolean isInsideLandX = attackPos.getX() >= Island.PADDING_X
                && attackPos.getX() < island.getWidth() - Island.PADDING_X;
        boolean isInsideLandY = attackPos.getY() >= Island.PADDING_Y
                && attackPos.getY() < island.getHeight() - Island.PADDING_Y;

        boolean canDrawWeapon = isInsideLandX && isInsideLandY;

        heroViewer.drawElement(hero, gui, "#D2B48C", canDrawWeapon);
        hudViewer.draw(island.getHero(), gui, "#76dfff", "#000000");
        boatViewer.drawElement(island.getBoat(), gui);
        for (Destructible d : island.getDestructibles()) {
            if (d instanceof Tree) {
                treeViewer.drawElement((Tree) d, gui);
            } else if (d instanceof Rock) {
                rockViewer.drawElement((Rock) d, gui);
            }
        }

        hudViewer.draw(island.getHero(), gui, "#76dfff", "#000000");

        if (getModel().areQuestsVisible()) {
            questViewer.draw(
                    gui,
                    getModel().getHero().getQuestManager(),
                    getModel().getWidth(),
                    QuestScope.ISLAND);
        }
    }

    private void drawBackground(Island island, GUI gui) {
        gui.drawRectangle(
                new Position(Island.PADDING_X, Island.PADDING_Y),
                island.getWidth() - 2 * Island.PADDING_X,
                island.getHeight() - 2 * Island.PADDING_Y,
                "#D2B48C",
                ' ');
    }

    private void drawWater(GUI gui, int width, int height) {
        gui.drawRectangle(
                new Position(0, 0),
                width,
                height - 2,
                "#76dfff",
                ' ');
    }
}