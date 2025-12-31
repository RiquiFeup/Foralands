package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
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
    private Hero hero;

    @BeforeEach
    void setUp() {
        island = Mockito.mock(Island.class);
        game = Mockito.mock(Game.class);
        hero = Mockito.mock(Hero.class);
        heroController = Mockito.mock(HeroController.class);

        Mockito.when(island.getHero()).thenReturn(hero);
        Mockito.when(hero.getHealth()).thenReturn(100);

        controller = new IslandController(island, heroController);
    }

    @Test
    void quitActionSetsPauseMenuState() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(any());
        verify(heroController, never()).step(any(), any(), anyLong());
    }

    @Test
    void nonQuitActionCallsHeroController() throws IOException {
        controller.step(game, GUI.ACTION.UP, 100);

        verify(heroController, times(1)).step(game, GUI.ACTION.UP, 100);
    }

    @Test
    void heroDeathSetsDeathMenuState() throws IOException {
        Mockito.when(hero.getHealth()).thenReturn(0);

        controller.step(game, GUI.ACTION.UP, 100);

        verify(game, times(1)).setState(any());
    }
}
