package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.model.game.items.Item;
import com.foralands.model.menu.ShopItem;
import com.foralands.model.menu.ShopMenu;
import com.foralands.states.State;
import com.foralands.model.game.quests.events.ItemCollectedEvent;

import java.io.IOException;

public class ShopController extends Controller<ShopMenu> {

    private final State previousState;

    public ShopController(ShopMenu menu, State previousState) {
        super(menu);
        this.previousState = previousState;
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
                buySelectedItem(game);
                break;
            case QUIT:
                game.setState(previousState);
                break;
            default:
                break;
        }
    }

    private void buySelectedItem(Game game) {
        ShopItem item = getModel().getSelectedItem();

        if (item != null && getModel().canAfford(item)) {
            Item bought = getModel().buyItem(item);

            if (bought != null) {
                getModel().getQuestManager().notify(new ItemCollectedEvent(
                        bought.getName(),
                        1
                ));
            }
        }
    }
}