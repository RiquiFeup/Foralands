package com.foralands.control.game;

import com.foralands.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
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
        Position currentPos = Mockito.mock(Position.class);
        Position nextPos = Mockito.mock(Position.class);

        Mockito.when(hero.getPosition()).thenReturn(currentPos);
        Mockito.when(currentPos.getUp()).thenReturn(nextPos);
        Mockito.when(island.isEmpty(nextPos)).thenReturn(true); //  ESSENCIAL

        controller.step(game, GUI.ACTION.UP, 0);

        Mockito.verify(hero, Mockito.times(1)).setPosition(nextPos);
    }

    @Test
    public void moveDown() {
        Position currentPos = Mockito.mock(Position.class);
        Position nextPos = Mockito.mock(Position.class);

        Mockito.when(hero.getPosition()).thenReturn(currentPos);
        Mockito.when(currentPos.getDown()).thenReturn(nextPos);
        Mockito.when(island.isEmpty(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.DOWN, 0);

        Mockito.verify(hero, Mockito.times(1)).setPosition(nextPos);
    }

    @Test
    public void moveLeft() {
        Position currentPos = Mockito.mock(Position.class);
        Position nextPos = Mockito.mock(Position.class);

        Mockito.when(hero.getPosition()).thenReturn(currentPos);
        Mockito.when(currentPos.getLeft()).thenReturn(nextPos);
        Mockito.when(island.isEmpty(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.LEFT, 0);

        Mockito.verify(hero, Mockito.times(1)).setPosition(nextPos);
    }

    @Test
    public void moveRight() {
        Position currentPos = Mockito.mock(Position.class);
        Position nextPos = Mockito.mock(Position.class);

        Mockito.when(hero.getPosition()).thenReturn(currentPos);
        Mockito.when(currentPos.getRight()).thenReturn(nextPos);
        Mockito.when(island.isEmpty(nextPos)).thenReturn(true);

        controller.step(game, GUI.ACTION.RIGHT, 0);

        Mockito.verify(hero, Mockito.times(1)).setPosition(nextPos);
    }

    @Test
    public void moveNone() {
        controller.step(game, GUI.ACTION.SELECT, 0);

        Mockito.verify(hero, Mockito.never()).setPosition(Mockito.any());
    }
}
