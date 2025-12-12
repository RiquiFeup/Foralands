package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.ShopController;
import com.foralands.model.menu.ShopMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.ShopViewer;

public class ShopState extends State<ShopMenu> {

    private final State previousState;

    public ShopState(ShopMenu menu, State previousState) {
        super(menu);
        this.previousState = previousState;
    }

    @Override
    protected Viewer<ShopMenu> getViewer() {
        return new ShopViewer(getModel());
    }

    @Override
    protected Controller<ShopMenu> getController() {
        return new ShopController(getModel(), previousState);
    }
}