package com.foralands.control.menu;

import com.foralands.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.menu.Menu;

import java.io.IOException;

public class MenuController extends Controller<Menu> {

    public MenuController(Menu menu) {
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
        }
    }

}
