package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.menu.MainMenuController;
import com.foralands.model.menu.MainMenu;
import com.foralands.view.Viewer;
import com.foralands.view.menu.MenuViewer;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainMenuStateTest {

    @Test
    public void testGetViewer() {
        MainMenu menu = Mockito.mock(MainMenu.class);
        MainMenuState state = new MainMenuState(menu);

        Viewer<MainMenu> viewer = state.getViewer();
        assertTrue(viewer instanceof MenuViewer);
    }

    @Test
    public void testGetController() {
        MainMenu menu = Mockito.mock(MainMenu.class);
        MainMenuState state = new MainMenuState(menu);

        Controller<MainMenu> controller = state.getController();
        assertTrue(controller instanceof MainMenuController);
    }
}
