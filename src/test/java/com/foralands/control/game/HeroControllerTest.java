package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class HeroControllerTest {

    private HeroController controller;
    private Island island;
    private Hero hero;
    private Game game;

    @BeforeEach
    public void setUp() {
        island = Mockito.mock(Island.class);
        hero = Mockito.mock(Hero.class);
        game = Mockito.mock(Game.class);

        Mockito.when(island.getHero()).thenReturn(hero);

        controller = new HeroController(island);
    }

    @Test
    public void moveUp() {
        controller.step(game, GUI.ACTION.UP, 0);

        Mockito.verify(hero, Mockito.times(1)).moveUp();
    }

    @Test
    public void moveDown() {
        controller.step(game, GUI.ACTION.DOWN, 0);
        Mockito.verify(hero, Mockito.times(1)).moveDown();
    }

    @Test
    public void moveLeft() {
        controller.step(game, GUI.ACTION.LEFT, 0);
        Mockito.verify(hero, Mockito.times(1)).moveLeft();
    }

    @Test
    public void moveRight() {
        controller.step(game, GUI.ACTION.RIGHT, 0);
        Mockito.verify(hero, Mockito.times(1)).moveRight();
    }

    @Test
    public void moveNone() {
        controller.step(game, GUI.ACTION.SELECT, 0);

        Mockito.verify(hero, Mockito.never()).moveUp();
        Mockito.verify(hero, Mockito.never()).moveDown();
        Mockito.verify(hero, Mockito.never()).moveLeft();
        Mockito.verify(hero, Mockito.never()).moveRight();
    }
}