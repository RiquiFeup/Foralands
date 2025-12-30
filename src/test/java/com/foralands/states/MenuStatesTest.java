package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.*;
import com.foralands.model.menu.*;
import com.foralands.view.Viewer;
import com.foralands.view.menu.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MenuStatesTest {

    @Test
    public void testPauseMenuState() {
        PauseMenu model = Mockito.mock(PauseMenu.class);
        State savedGame = Mockito.mock(State.class);
        PauseMenuState state = new PauseMenuState(model, savedGame);

        assertNotNull(state.getModel());
        assertTrue(state.getController() instanceof PauseMenuController);
        assertTrue(state.getViewer() instanceof PauseMenuViewer);
    }

    @Test
    public void testInventoryState() {
        InventoryMenu model = Mockito.mock(InventoryMenu.class);
        State previousState = Mockito.mock(State.class);
        InventoryState state = new InventoryState(model, previousState);

        assertNotNull(state.getModel());
        assertTrue(state.getController() instanceof InventoryController);
        assertTrue(state.getViewer() instanceof InventoryViewer);
    }

    @Test
    public void testDeathMenuState() {
        DeathMenu model = Mockito.mock(DeathMenu.class);
        DeathMenuState state = new DeathMenuState(model);

        assertNotNull(state.getModel());
        assertTrue(state.getController() instanceof DeathMenuController);
        assertTrue(state.getViewer() instanceof DeathMenuViewer);
    }

    @Test
    public void testRulesMenuState() {
        RulesMenu model = Mockito.mock(RulesMenu.class);
        State previousState = Mockito.mock(State.class);
        RulesMenuState state = new RulesMenuState(model, previousState);

        assertNotNull(state.getModel());
        assertTrue(state.getController() instanceof RulesController);
        assertTrue(state.getViewer() instanceof RulesMenuViewer);
    }

    @Test
    public void testShopState() {
        ShopMenu model = Mockito.mock(ShopMenu.class);
        State previousState = Mockito.mock(State.class);
        ShopState state = new ShopState(model, previousState);

        assertNotNull(state.getModel());
        assertTrue(state.getController() instanceof ShopController);
        assertTrue(state.getViewer() instanceof ShopViewer);
    }

    @Test
    public void testWinMenuState() {
        WinMenu model = Mockito.mock(WinMenu.class);
        WinMenuState state = new WinMenuState(model);

        assertNotNull(state.getModel());
        assertTrue(state.getController() instanceof WinMenuController);
        assertTrue(state.getViewer() instanceof WinMenuViewer);
    }
}
