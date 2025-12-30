package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.Sword;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.menu.ShopItem;
import com.foralands.model.menu.ShopMenu;
import com.foralands.states.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.List;

import static org.mockito.Mockito.*;

public class ShopControllerTest {

    private ShopController controller;
    private ShopMenu menu;
    private State<?> previousState;
    private Game game;
    private QuestManager questManager;
    private Inventory playerInventory;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(ShopMenu.class);
        previousState = Mockito.mock(State.class);
        game = Mockito.mock(Game.class);
        questManager = Mockito.mock(QuestManager.class);
        playerInventory = Mockito.mock(Inventory.class);

        when(menu.getQuestManager()).thenReturn(questManager);
        when(menu.getPlayerInventory()).thenReturn(playerInventory);

        controller = new ShopController(menu, previousState);
    }

    @Test
    public void testNavigateUp() throws IOException {
        controller.step(game, GUI.ACTION.UP, 0);

        verify(menu, times(1)).previousEntry();
    }

    @Test
    public void testNavigateDown() throws IOException {
        controller.step(game, GUI.ACTION.DOWN, 0);

        verify(menu, times(1)).nextEntry();
    }

    @Test
    public void testQuitReturnsToPreviousState() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(previousState);
    }

    @Test
    public void testBuyItemWhenAffordable() throws IOException {
        ShopItem shopItem = Mockito.mock(ShopItem.class);
        Sword boughtItem = new Sword("Wooden Sword", 1);

        when(menu.getSelectedItem()).thenReturn(shopItem);
        when(menu.canAfford(shopItem)).thenReturn(true);
        when(menu.buyItem(shopItem)).thenReturn(boughtItem);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(menu, times(1)).buyItem(shopItem);
        verify(questManager, times(1)).notify(any());
    }

    @Test
    public void testCannotBuyItemWhenNotAffordable() throws IOException {
        ShopItem shopItem = Mockito.mock(ShopItem.class);

        when(menu.getSelectedItem()).thenReturn(shopItem);
        when(menu.canAfford(shopItem)).thenReturn(false);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(menu, never()).buyItem(any());
        verify(questManager, never()).notify(any());
    }

    @Test
    public void testSelectNullItemDoesNothing() throws IOException {
        when(menu.getSelectedItem()).thenReturn(null);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(menu, never()).buyItem(any());
        verify(questManager, never()).notify(any());
    }

    @Test
    public void testBuyItemReturnsNullDoesNotNotify() throws IOException {
        ShopItem shopItem = Mockito.mock(ShopItem.class);

        when(menu.getSelectedItem()).thenReturn(shopItem);
        when(menu.canAfford(shopItem)).thenReturn(true);
        when(menu.buyItem(shopItem)).thenReturn(null);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(menu, times(1)).buyItem(shopItem);
        verify(questManager, never()).notify(any());
    }

    @Test
    public void testOtherActionsDoNothing() throws IOException {
        controller.step(game, GUI.ACTION.LEFT, 0);

        verify(menu, never()).previousEntry();
        verify(menu, never()).nextEntry();
        verify(game, never()).setState(any());
    }
}
