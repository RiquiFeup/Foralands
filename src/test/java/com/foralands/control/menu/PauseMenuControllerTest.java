package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.PauseMenu;
import com.foralands.states.MainMenuState;
import com.foralands.states.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class PauseMenuControllerTest {

    private PauseMenuController controller;
    private PauseMenu menu;
    private State<?> savedGame;
    private Game game;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(PauseMenu.class);
        savedGame = Mockito.mock(State.class);
        game = Mockito.mock(Game.class);

        controller = new PauseMenuController(menu, savedGame);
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
    public void testSelectResume() throws IOException {
        Entry resumeEntry = new Entry("Resume", Entry.Type.RESUME);
        when(menu.getCurrentEntry()).thenReturn(resumeEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(savedGame);
    }

    @Test
    public void testSelectMainMenu() throws IOException {
        Entry mainMenuEntry = new Entry("Main Menu", Entry.Type.MAIN_MENU);
        when(menu.getCurrentEntry()).thenReturn(mainMenuEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(argThat(state -> state instanceof MainMenuState));
    }

    @Test
    public void testSelectPlayAgainIgnored() throws IOException {
        Entry playAgainEntry = new Entry("Play Again", Entry.Type.PLAY_AGAIN);
        when(menu.getCurrentEntry()).thenReturn(playAgainEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, never()).setState(any());
    }

    @Test
    public void testOtherEntryTypesIgnored() throws IOException {
        Entry otherEntry = new Entry("Unknown", Entry.Type.NONE);
        when(menu.getCurrentEntry()).thenReturn(otherEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, never()).setState(any());
    }
}
