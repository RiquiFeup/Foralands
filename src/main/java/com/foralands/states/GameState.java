package com.foralands.states;

import com.foralands.control.Controller;
//import com.foralands.control.game.GameController;
import com.foralands.model.game.Island;
import com.foralands.view.Viewer;

public class GameState extends State<Island>{

    public GameState(Island model) {
        super(model);
    }

    @Override
    protected Viewer getViewer() {
        return null;
    }

    @Override
    protected Controller getController() {
        return null;
    }
}
