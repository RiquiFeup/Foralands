package com.foralands.states;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.view.Viewer;
import java.io.IOException;

public abstract class State<T> {
    private final T model;
    private Controller<T> controller;
    private Viewer<T> viewer;

    public State(T model) {
        this.model = model;
    }

    protected abstract Viewer<T> getViewer();
    protected abstract Controller<T> getController();

    public T getModel() {
        return model;
    }

    public Viewer<T> getStateViewer() {
        if (viewer == null) viewer = getViewer();
        return viewer;
    }

    public void step(Game game, GUI gui, long time) throws IOException {

        if (controller == null) controller = getController();
        if (viewer == null) viewer = getViewer();

        GUI.ACTION action = gui.getNextAction();
        controller.step(game, action, time);
        viewer.draw(gui);
    }
}