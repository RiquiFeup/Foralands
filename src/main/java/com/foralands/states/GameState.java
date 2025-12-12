package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.game.GameController;
import com.foralands.control.game.IslandController;
import com.foralands.model.game.Island;
import com.foralands.view.Viewer;
import com.foralands.view.game.GameViewer;
import com.foralands.view.game.IslandViewer;

public class GameState extends State<Island> {

    public GameState(Island island) {
        super(island);
    }

    @Override
    protected Viewer<Island> getViewer() {
        return new GameViewer<>(getModel(), new IslandViewer(getModel()));
    }

    @Override
    protected Controller<Island> getController() {
        return new IslandController(getModel());
    }
}