package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.menu.RulesMenu;
import com.foralands.states.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class RulesControllerTest {

    private RulesController<?> controller;
    private RulesMenu menu;
    private State<?> previousState;
    private Game game;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(RulesMenu.class);
        previousState = Mockito.mock(State.class);
        game = Mockito.mock(Game.class);

        controller = new RulesController<>(menu, previousState);
    }

    @Test
    public void testQuitReturnsToPreviousState() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(previousState);
    }

    @Test
    public void testSelectReturnsToPreviousState() throws IOException {
        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(game, times(1)).setState(previousState);
    }

    @Test
    public void testOtherActionsDoNothing() throws IOException {
        controller.step(game, GUI.ACTION.UP, 0);

        verify(game, never()).setState(any());
    }

    @Test
    public void testDownActionDoesNothing() throws IOException {
        controller.step(game, GUI.ACTION.DOWN, 0);

        verify(game, never()).setState(any());
    }

    @Test
    public void testLeftActionDoesNothing() throws IOException {
        controller.step(game, GUI.ACTION.LEFT, 0);

        verify(game, never()).setState(any());
    }
}
