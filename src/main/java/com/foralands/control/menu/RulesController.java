package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.menu.RulesMenu;
import com.foralands.states.State;

import java.io.IOException;

public class RulesController<T> extends Controller<RulesMenu> {

    private final State<T> previousState;

    public RulesController(RulesMenu menu, State<T> previousState) {
        super(menu);
        this.previousState = previousState;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT || action == GUI.ACTION.SELECT) {
            game.setState(previousState);
        }
    }
}