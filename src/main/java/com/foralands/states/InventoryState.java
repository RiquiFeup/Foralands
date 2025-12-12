package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.InventoryController;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.InventoryViewer;

public class InventoryState extends State<InventoryMenu> {

    private final InventoryController controller;
    private final InventoryViewer viewer;

    public InventoryState(InventoryMenu model, IslandState previousState) {
        super(model);

        this.controller = new InventoryController(model, previousState);
        this.viewer = new InventoryViewer(model);

    }

    @Override
    protected Viewer<InventoryMenu> getViewer() {
        return viewer;
    }

    @Override
    protected Controller<InventoryMenu> getController() {
        return controller;
    }
}