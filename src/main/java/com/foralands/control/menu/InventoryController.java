package com.foralands.control.menu;

import com.foralands.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.items.Item;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.model.game.items.Equipment;
import java.io.IOException;
import com.foralands.states.State;
import com.foralands.model.game.HeroEnvironment;

public class InventoryController extends MenuController<InventoryMenu> {

    private final State<?> previousState;

    public InventoryController(InventoryMenu menu, State<?> previousState) {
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

        if (selectedItem instanceof Equipment) {
            if (previousState.getModel() instanceof HeroEnvironment) {
                ((HeroEnvironment) previousState.getModel()).getHero().setEquipped((Equipment) selectedItem);
                game.setState(previousState);
            }
        }
    }
}