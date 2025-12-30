package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.menu.DeathMenu;
import com.foralands.model.menu.Entry;
import com.foralands.states.IslandState;
import com.foralands.states.MainMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class DeathMenuControllerTest {

    private DeathMenuController controller;
    private DeathMenu menu;
    private Game game;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(DeathMenu.class);
        game = Mockito.mock(Game.class);

        controller = new DeathMenuController(menu);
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
    public void testSelectPlayAgain() throws IOException {
        Entry playAgainEntry = new Entry("Play Again", Entry.Type.PLAY_AGAIN);
        when(menu.getCurrentEntry()).thenReturn(playAgainEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(argThat(state -> state instanceof IslandState));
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
}
