package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.RulesController;
import com.foralands.model.menu.RulesMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.RulesMenuViewer;

public class RulesMenuState<T> extends State<RulesMenu> {

    private final State<T> previousState;

    public RulesMenuState(RulesMenu model, State<T> previousState) {
        super(model);
        this.previousState = previousState;
    }

    @Override
    protected Viewer<RulesMenu> getViewer() {
        return new RulesMenuViewer(getModel());
    }

    @Override
    protected Controller<RulesMenu> getController() {
        return new RulesController<>(getModel(), previousState);
    }
}