package com.foralands.control.game;

import com.foralands.control.Controller;
import com.foralands.model.game.Island;

public abstract class GameController extends Controller<Island> {

    public GameController(Island island) {
        super(island);
    }
}