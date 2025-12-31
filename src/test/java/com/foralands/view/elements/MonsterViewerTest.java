package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Monster;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class MonsterViewerTest {

    private MonsterViewer viewer;
    private GUI gui;
    private Monster monster;

    @BeforeEach
    public void setUp() {
        viewer = new MonsterViewer();
        gui = Mockito.mock(GUI.class);
        monster = Mockito.mock(Monster.class);
    }

    @Test
    public void testDrawElement() {
        when(monster.getPosition()).thenReturn(new Position(8, 8));
        String bg = "#000000";

        viewer.drawElement(monster, gui, bg);

        verify(gui).drawText(eq(new Position(8, 8)), eq("⚗"), eq("#FF0000"), eq("#000000"));
    }

    @Test
    public void testDrawSpriteElement() {
        when(monster.getPosition()).thenReturn(new Position(3, 4));
        Position offset = new Position(5, 5);

        viewer.drawSpriteElement(monster, gui, offset);

        verify(gui).drawSprite(eq(new Position(29, 37)), eq("resources/dungeon/monster/orc_down.png"));
    }

    @Test
    public void testDrawElementDefault() {
        when(monster.getPosition()).thenReturn(new Position(5, 5));
        viewer.drawElement(monster, gui);
        verify(gui).drawText(eq(new Position(5, 5)), eq("⚗"), eq("#FF0000"), eq("#000000"));
    }
}
