package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.WinMenu;
import com.foralands.states.MainMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class WinMenuControllerTest {

    private WinMenuController controller;
    private WinMenu menu;
    private Game game;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(WinMenu.class);
        game = Mockito.mock(Game.class);

        controller = new WinMenuController(menu);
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
    public void testSelectMainMenu() throws IOException {
        Entry mainMenuEntry = new Entry("Main Menu", Entry.Type.MAIN_MENU);
        when(menu.getCurrentEntry()).thenReturn(mainMenuEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(argThat(state -> state instanceof MainMenuState));
    }

    @Test
    public void testSelectExit() throws IOException {
        Entry exitEntry = new Entry("Exit", Entry.Type.EXIT);
        when(menu.getCurrentEntry()).thenReturn(exitEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(null);
    }

    @Test
    public void testOtherEntryTypesIgnored() throws IOException {
        Entry otherEntry = new Entry("Unknown", Entry.Type.NONE);
        when(menu.getCurrentEntry()).thenReturn(otherEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, never()).setState(any());
    }
}
