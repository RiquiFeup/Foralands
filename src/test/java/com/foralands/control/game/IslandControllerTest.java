package com.foralands.control.game;

import com.foralands.Game;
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

        controller = new IslandController(island);

        heroController = Mockito.mock(HeroController.class);

        try {
            var field = IslandController.class.getDeclaredField("heroController");
            field.setAccessible(true);
            field.set(controller, heroController);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void quitActionChangesGameState() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(null);
        verify(heroController, never()).step(any(), any(), anyLong());
    }

    @Test
    void nonQuitActionCallsHeroController() throws IOException {
        controller.step(game, GUI.ACTION.UP, 100);

        verify(heroController, times(1)).step(game, GUI.ACTION.UP, 100);
        verify(game, never()).setState(null);
    }

    @Test
    void noneActionStillCallsHeroController() throws IOException {
        controller.step(game, GUI.ACTION.NONE, 50);

        verify(heroController, times(1)).step(game, GUI.ACTION.NONE, 50);
        verify(game, never()).setState(null);
    }
}
