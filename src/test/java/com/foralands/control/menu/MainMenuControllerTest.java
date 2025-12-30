package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import com.foralands.states.IslandState;
import com.foralands.states.RulesMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MainMenuControllerTest {

    private MainMenuController controller;
    private MainMenu menu;
    private Game game;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(MainMenu.class);
        game = Mockito.mock(Game.class);

        controller = new MainMenuController(menu);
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
    public void testSelectStartGame() throws IOException {
        Entry startEntry = new Entry("Start Game", Entry.Type.START_GAME);
        when(menu.getCurrentEntry()).thenReturn(startEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(argThat(state -> state instanceof IslandState));
    }

    @Test
    public void testSelectRules() throws IOException {
        Entry rulesEntry = new Entry("Rules", Entry.Type.RULES);
        when(menu.getCurrentEntry()).thenReturn(rulesEntry);
        when(game.getState()).thenReturn(null);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(argThat(state -> state instanceof RulesMenuState));
    }

    @Test
    public void testSelectExit() throws IOException {
        Entry exitEntry = new Entry("Exit", Entry.Type.EXIT);
        when(menu.getCurrentEntry()).thenReturn(exitEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(null);
    }

    @Test
    public void testSelectUnhandledEntry() throws IOException {
        Entry unhandledEntry = new Entry("Unhandled", Entry.Type.PLAY_AGAIN);
        when(menu.getCurrentEntry()).thenReturn(unhandledEntry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, never()).setState(any());
    }

    @Test
    public void testOtherActionsIgnored() throws IOException {
        controller.step(game, GUI.ACTION.LEFT, 0);

        verify(menu, never()).previousEntry();
        verify(menu, never()).nextEntry();
        verify(game, never()).setState(any());
    }
}
