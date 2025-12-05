package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.MainMenuController;
import com.foralands.model.menu.MainMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.MainMenuViewer;

public class MainMenuState extends State<MainMenu> {
    public MainMenuState(MainMenu model) {
        super(model);
    }

    @Override
    protected Viewer<MainMenu> getViewer() {
        return new MainMenuViewer(getModel());
    }

    @Override
    protected Controller<MainMenu> getController() {
        return new MainMenuController(getModel());
    }
}