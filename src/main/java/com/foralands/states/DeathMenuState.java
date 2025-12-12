package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.DeathMenuController;
import com.foralands.model.menu.DeathMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.DeathMenuViewer;

public class DeathMenuState extends State<DeathMenu> {
    public DeathMenuState(DeathMenu model) {
        super(model);
    }

    @Override
    protected Viewer<DeathMenu> getViewer() {
        return new DeathMenuViewer(getModel());
    }

    @Override
    protected Controller<DeathMenu> getController() {
        return new DeathMenuController(getModel());
    }
}
