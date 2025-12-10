package com.foralands.control.menu;

import com.foralands.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.items.Item;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.states.GameState;

import java.io.IOException;


public class InventoryController extends MenuController<InventoryMenu> {

    private final GameState previousState;

    public InventoryController(InventoryMenu menu, GameState previousState) {
        super(menu);
        this.previousState = previousState;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {

        if (action == GUI.ACTION.QUIT || action == GUI.ACTION.INVENTORY) {
            game.setState(previousState);
            return;
        }
        super.step(game, action, time);
    }

    @Override
    protected void execute(Game game, Entry entry) {

        Item selectedItem = getModel().getSelectedItem();

        if (selectedItem != null) {
            System.out.println("Selecionaste: " + selectedItem.getName());

        }
    }
}