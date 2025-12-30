package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class HeroViewerTest {

    private HeroViewer viewer;
    private GUI gui;
    private Hero hero;

    @BeforeEach
    public void setUp() {
        viewer = new HeroViewer();
        gui = Mockito.mock(GUI.class);
        hero = Mockito.mock(Hero.class);
    }

    @Test
    public void testDrawElementUp() {
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.isAttacking()).thenReturn(false);

        viewer.drawElement(hero, gui);

        verify(gui).drawText(eq(new Position(5, 5)), eq("▲"), eq("#FFFFFF"), eq("#D2B48C"));
    }

    @Test
    public void testDrawElementDownAndAttacking() {
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(hero.getDirection()).thenReturn(Hero.Direction.DOWN);
        when(hero.isAttacking()).thenReturn(true);

        viewer.drawElement(hero, gui);

        verify(gui).drawText(eq(new Position(5, 5)), eq("▼"), eq("#FFFFFF"), eq("#D2B48C"));
        verify(gui).drawText(eq(new Position(5, 6)), eq("|"), eq("#FF7F00"), eq("#D2B48C"));
    }

    @Test
    public void testDrawElementLeftAndAttacking() {
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(hero.getDirection()).thenReturn(Hero.Direction.LEFT);
        when(hero.isAttacking()).thenReturn(true);

        viewer.drawElement(hero, gui);

        verify(gui).drawText(eq(new Position(5, 5)), eq("◀"), eq("#FFFFFF"), eq("#D2B48C"));
        verify(gui).drawText(eq(new Position(4, 5)), eq("-"), eq("#FF7F00"), eq("#D2B48C"));
    }

    @Test
    public void testDrawElementRight() {
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        when(hero.getDirection()).thenReturn(Hero.Direction.RIGHT);
        when(hero.isAttacking()).thenReturn(false);

        viewer.drawElement(hero, gui);

        verify(gui).drawText(eq(new Position(5, 5)), eq("▶"), eq("#FFFFFF"), eq("#D2B48C"));
    }

    @Test
    public void testDrawSpriteElement() {
        when(hero.getPosition()).thenReturn(new Position(2, 2));
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.isAttacking()).thenReturn(false);
        Position offset = new Position(10, 10);

        viewer.drawSpriteElement(hero, gui, "island", offset, true);

        verify(gui).drawSprite(eq(new Position(26, 26)), eq("resources/island/hero/player_up.png"));
    }

    @Test
    public void testDrawSpriteElementAttacking() {
        when(hero.getPosition()).thenReturn(new Position(2, 2));
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.isAttacking()).thenReturn(true);

        Position offset = new Position(10, 10);

        viewer.drawSpriteElement(hero, gui, "island", offset, true);

        verify(gui).drawSprite(eq(new Position(26, 26)), eq("resources/island/hero/player_up.png"));

        verify(gui).drawRectangle(eq(new Position(32, 24)), eq(4), eq(2), eq("#FFD700"), anyChar());
    }
}
