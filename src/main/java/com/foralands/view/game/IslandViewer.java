package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Tree;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.TreeViewer;

public class IslandViewer {

    private final HeroViewer heroViewer = new HeroViewer();
    private final TreeViewer treeViewer = new TreeViewer();

    public void draw(Island island, GUI gui) {
        drawBackground(island, gui);
        heroViewer.drawElement(island.getHero(), gui);

        for (Tree t : island.getTrees()) {
            treeViewer.drawElement(t, gui);
        }
    }

    private void drawBackground(Island island, GUI gui) {
        gui.drawRectangle(
                new Position(0, 0),
                island.getWidth(),
                island.getHeight(),
                "#D2B48C",
                ' '
        );
    }
}
