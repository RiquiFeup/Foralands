package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.WinMenuController;
import com.foralands.model.menu.WinMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.WinMenuViewer;

public class WinMenuState extends State<WinMenu> {
    public WinMenuState(WinMenu model) {
        super(model);
    }

    @Override
    protected Viewer<WinMenu> getViewer() {
        return new WinMenuViewer(getModel());
    }

    @Override
    protected Controller<WinMenu> getController() {
        return new WinMenuController(getModel());
    }
}