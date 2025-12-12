package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.view.Viewer;

import java.io.IOException;


public class GameViewer<T> extends Viewer<T> {

    private final Viewer<T> worldViewer;

    public GameViewer(T model, Viewer<T> worldViewer) {
        super(model);
        this.worldViewer = worldViewer;
    }

    @Override
    public void drawElements(GUI gui) throws IOException {
        worldViewer.draw(gui);
    }
}