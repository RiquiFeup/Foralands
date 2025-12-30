package com.foralands.Application;

import com.foralands.control.Controller;
import com.foralands.gui.GUI;
import com.foralands.states.MainMenuState;
import com.foralands.states.State;
import com.foralands.view.Viewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class GameTest {

    private Game game;
    private GUI gui;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        game = new Game(gui);
    }

    @Test
    void testInitialState() {
        assertNotNull(game.getState());
        assertTrue(game.getState() instanceof MainMenuState);
    }

    @Test
    void testSetState() {
        State newState = mock(State.class);
        game.setState(newState);
        assertEquals(newState, game.getState());
    }

    @Test
    void testStartLoopRunsAndCloses() throws IOException {
        State<Object> stubState = spy(new State<>(null) {
            @Override
            protected Viewer<Object> getViewer() {
                return mock(Viewer.class);
            }

            @Override
            protected Controller<Object> getController() {
                return mock(Controller.class);
            }

            @Override
            public void step(Game game, GUI gui, long time) {
                game.setState(null);
            }
        });

        game.setState(stubState);
        game.start();

        verify(stubState, times(1)).step(eq(game), eq(gui), anyLong());
    }

    @Test
    void testSetStateToNull() {
        game.setState(null);
        assertNull(game.getState());
    }

    @Test
    void testMultipleStateChanges() {
        State state1 = mock(State.class);
        State state2 = mock(State.class);
        State state3 = mock(State.class);

        game.setState(state1);
        assertEquals(state1, game.getState());

        game.setState(state2);
        assertEquals(state2, game.getState());

        game.setState(state3);
        assertEquals(state3, game.getState());
    }

    @Test
    void testStartClosesGUIOnExit() throws IOException {
        State<Object> stubState = spy(new State<>(null) {
            @Override
            protected Viewer<Object> getViewer() {
                return mock(Viewer.class);
            }

            @Override
            protected Controller<Object> getController() {
                return mock(Controller.class);
            }

            @Override
            public void step(Game game, GUI gui, long time) {
                game.setState(null);
            }
        });

        game.setState(stubState);
        game.start();

        verify(gui, times(1)).close();
    }

    @Test
    void testStartRunsMultipleIterations() throws IOException {
        State<Object> stubState = spy(new State<>(null) {
            @Override
            protected Viewer<Object> getViewer() {
                return mock(Viewer.class);
            }

            @Override
            protected Controller<Object> getController() {
                return mock(Controller.class);
            }

            int count = 0;

            @Override
            public void step(Game game, GUI gui, long time) {
                count++;
                if (count >= 3) {
                    game.setState(null);
                }
            }
        });

        game.setState(stubState);
        game.start();

        verify(stubState, times(3)).step(eq(game), eq(gui), anyLong());
        verify(gui, times(1)).close();
    }

    @Test
    void testStartWithNullInitialState() throws IOException {
        game.setState(null);
        game.start();

        verify(gui, times(1)).close();
    }

    @Test
    void testGetStateAfterConstruction() {
        Game newGame = new Game(gui);
        State initialState = newGame.getState();
        assertNotNull(initialState);
        assertTrue(initialState instanceof MainMenuState);
    }

    @Test
    void testStartHandlesStateTransitions() throws IOException {
        State<Object> state2 = spy(new State<>(null) {
            @Override
            protected Viewer<Object> getViewer() {
                return mock(Viewer.class);
            }

            @Override
            protected Controller<Object> getController() {
                return mock(Controller.class);
            }

            @Override
            public void step(Game game, GUI gui, long time) {
                game.setState(null);
            }
        });

        State<Object> state1 = spy(new State<>(null) {
            @Override
            protected Viewer<Object> getViewer() {
                return mock(Viewer.class);
            }

            @Override
            protected Controller<Object> getController() {
                return mock(Controller.class);
            }

            @Override
            public void step(Game game, GUI gui, long time) {
                game.setState(state2);
            }
        });

        game.setState(state1);
        game.start();

        verify(state1, times(1)).step(eq(game), eq(gui), anyLong());
        verify(state2, times(1)).step(eq(game), eq(gui), anyLong());
        verify(gui, times(1)).close();
    }

    @Test
    void testGameWithMockedGUI() {
        GUI mockGUI = mock(GUI.class);
        Game testGame = new Game(mockGUI);

        assertNotNull(testGame.getState());
    }
}
