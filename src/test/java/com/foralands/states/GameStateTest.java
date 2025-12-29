package com.foralands.states;

import com.foralands.Application.Game;
import com.foralands.control.Controller;
import com.foralands.control.game.IslandController;
import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.view.game.GameViewer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class GameStateTest {

    private Island model;
    private Game game;
    private GUI gui;

    private Controller<Island> controllerMock;
    private GameViewer viewerMock;

    private IslandState state;

    @BeforeEach
    public void setup() {
        model = mock(Island.class);
        game = mock(Game.class);
        gui = mock(GUI.class);

        controllerMock = mock(IslandController.class);
        viewerMock = mock(GameViewer.class);
    }

    @Test
    public void gameStateStep() throws IOException {

        when(gui.getNextAction()).thenReturn(GUI.ACTION.NONE);
        state = new IslandState(model) {
            @Override
            protected GameViewer getViewer() {
                return viewerMock;
            }

            @Override
            protected Controller<Island> getController() {
                return controllerMock;
            }
        };

        long time = 0;

        state.step(game, gui, time);

        verify(gui, times(1)).getNextAction();
        verify(controllerMock, times(1)).step(game, GUI.ACTION.NONE, time);
        verify(viewerMock, times(1)).draw(gui);
    }
}
