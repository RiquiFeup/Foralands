package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.view.Viewer;

import java.io.IOException;

public class GameViewer extends Viewer<Island> {

    private IslandViewer islandViewer = new IslandViewer();

    public GameViewer(Island island) {
        super(island);
    }

    public GameViewer(Island island, IslandViewer islandViewer) {
        super(island);
        this.islandViewer = islandViewer;
    }

    @Override
    protected void drawElements(GUI gui){
        islandViewer.draw(getModel(), gui);
    }

}
