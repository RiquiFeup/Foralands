package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.PauseMenuController;
import com.foralands.model.menu.PauseMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.PauseMenuViewer;


public class PauseMenuState extends State<PauseMenu> {
    private final State savedGame;

    public PauseMenuState(PauseMenu model, State savedGame) {
        super(model);
        this.savedGame = savedGame;
    }

    @Override
    protected Controller<PauseMenu> getController() {
        return new PauseMenuController(getModel(), savedGame);
    }

    @Override
    protected Viewer<PauseMenu> getViewer() {
        return new PauseMenuViewer(getModel());
    }
}
