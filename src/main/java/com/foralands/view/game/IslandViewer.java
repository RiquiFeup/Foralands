package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Tree;
import com.foralands.view.Viewer;
import com.foralands.view.elements.BoatViewer;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.TreeViewer;

public class IslandViewer extends Viewer<Island> {

    private final HeroViewer heroViewer = new HeroViewer();
    private final TreeViewer treeViewer = new TreeViewer();
    private final BoatViewer boatViewer = new BoatViewer();
    private final HUDViewer hudViewer = new HUDViewer();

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
        heroViewer.drawElement(island.getHero(), gui);
        boatViewer.drawElement(island.getBoat(), gui);

        for (Tree t : island.getTrees()) {
            treeViewer.drawElement(t, gui);
        }

        hudViewer.draw(island.getHero(), gui);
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
                new com.foralands.model.Position(0, 0),
                width,
                height-2,
                "#76dfff",
                ' ');
    }
}
