package com.foralands.control;

import com.foralands.Game;
import com.foralands.gui.GUI;

import java.io.IOException;

public abstract class Controller<T> {

    private final T model;package com.foralands.control;

import com.aor.foralands.Game;
import com.aor.foralands.gui.GUI;

import java.io.IOException;


    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void step(Game game, GUI.ACTION action, long time) throws IOException;
}