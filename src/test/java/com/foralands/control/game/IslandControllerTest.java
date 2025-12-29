package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

class IslandControllerTest {

    private Island island;
    private Game game;
    private IslandController controller;
    private HeroController heroController;

    @BeforeEach
    void setUp() {
        island = Mockito.mock(Island.class);
        game = Mockito.mock(Game.class);

        heroController = Mockito.mock(HeroController.class);

        controller = new IslandController(island, heroController);
    }

    @Test
    void quitActionStateTest() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(null);

        verify(heroController, never()).step(any(), any(), anyLong());
    }

    @Test
    void nonQuitActionHeroControllerTest() throws IOException {
        controller.step(game, GUI.ACTION.UP, 100);

        verify(heroController, times(1)).step(game, GUI.ACTION.UP, 100);

        verify(game, never()).setState(any());
    }
}
