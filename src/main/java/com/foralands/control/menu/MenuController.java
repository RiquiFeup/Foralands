package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.Menu;

import java.io.IOException;

public abstract class MenuController<T extends Menu> extends Controller<T> {

    public MenuController(T menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                execute(game, getModel().getCurrentEntry());
                break;
        }
    }

    protected abstract void execute(Game game, Entry entry);
}