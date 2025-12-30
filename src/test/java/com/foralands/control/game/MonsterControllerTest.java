package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MonsterControllerTest {

    private MonsterController controller;
    private Dungeon dungeon;
    private Hero hero;
    private Game game;

    @BeforeEach
    public void setUp() {
        dungeon = Mockito.mock(Dungeon.class);
        hero = Mockito.mock(Hero.class);
        game = Mockito.mock(Game.class);

        when(dungeon.getHero()).thenReturn(hero);

        controller = new MonsterController(dungeon);
    }

    @Test
    public void testMonsterMovesTowardHeroHorizontally() throws IOException {
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(10, 5));
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(dungeon.getMonsters()).thenReturn(List.of(monster));
        when(dungeon.isWalkable(any())).thenReturn(true);

        controller.step(game, GUI.ACTION.NONE, 0);

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(monster, atLeastOnce()).setPosition(new Position(9, 5));
    }

    @Test
    public void testMonsterMovesTowardHeroVertically() throws IOException {
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(5, 10));
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(dungeon.getMonsters()).thenReturn(List.of(monster));
        when(dungeon.isWalkable(new Position(5, 9))).thenReturn(true);

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(monster, atLeastOnce()).setPosition(new Position(5, 9));
    }

    @Test
    public void testMonsterDoesNotMoveBeforeInterval() throws IOException {
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(10, 5));
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(dungeon.getMonsters()).thenReturn(List.of(monster));

        controller.step(game, GUI.ACTION.NONE, 0);
        controller.step(game, GUI.ACTION.NONE, 400);

        verify(monster, atMost(1)).setPosition(any());
    }

    @Test
    public void testMonsterAttacksHeroOnCollision() throws IOException {
        Monster monster = Mockito.mock(Monster.class);
        Position sharedPos = new Position(5, 5);

        when(monster.getPosition()).thenReturn(sharedPos);
        when(hero.getPosition()).thenReturn(sharedPos);
        when(dungeon.getMonsters()).thenReturn(List.of(monster));

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(hero, times(1)).decreaseHealth(5);
    }

    @Test
    public void testMonsterCannotMoveIntoBlockedTile() throws IOException {
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(10, 5));
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(dungeon.getMonsters()).thenReturn(List.of(monster));
        when(dungeon.isWalkable(any())).thenReturn(false);

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(monster, never()).setPosition(any());
    }

    @Test
    public void testMonsterCannotMoveIntoAnotherMonster() throws IOException {
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(10, 5));
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(dungeon.getMonsters()).thenReturn(List.of(monster));
        when(dungeon.isWalkable(new Position(9, 5))).thenReturn(false);
        when(dungeon.isWalkable(new Position(10, 4))).thenReturn(false);

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(monster, never()).setPosition(any());
    }

    @Test
    public void testMultipleMonstersMove() throws IOException {
        Monster monster1 = Mockito.mock(Monster.class);
        Monster monster2 = Mockito.mock(Monster.class);

        when(monster1.getPosition()).thenReturn(new Position(10, 5));
        when(monster2.getPosition()).thenReturn(new Position(5, 10));
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(dungeon.getMonsters()).thenReturn(List.of(monster1, monster2));
        when(dungeon.isWalkable(any())).thenReturn(true);

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(monster1, times(1)).setPosition(any());
        verify(monster2, times(1)).setPosition(any());
    }

    @Test
    public void testNoMonstersNoAction() throws IOException {
        when(dungeon.getMonsters()).thenReturn(new ArrayList<>());

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(hero, never()).decreaseHealth(anyInt());
    }

    @Test
    public void testMonsterTriesYIfXBlocked() throws IOException {
        Monster monster = Mockito.mock(Monster.class);

        when(monster.getPosition()).thenReturn(new Position(2, 2));
        when(hero.getPosition()).thenReturn(new Position(0, 0));
        when(dungeon.getMonsters()).thenReturn(List.of(monster));

        when(dungeon.isWalkable(new Position(1, 2))).thenReturn(false);
        when(dungeon.isWalkable(new Position(2, 1))).thenReturn(true);

        controller.step(game, GUI.ACTION.NONE, 600);

        verify(monster, times(1)).setPosition(new Position(2, 1));
    }
}
