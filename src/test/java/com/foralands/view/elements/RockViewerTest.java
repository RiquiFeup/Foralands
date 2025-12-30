package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Rock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class RockViewerTest {

    private RockViewer viewer;
    private GUI gui;
    private Rock rock;

    @BeforeEach
    public void setUp() {
        viewer = new RockViewer();
        gui = Mockito.mock(GUI.class);
        rock = Mockito.mock(Rock.class);
    }

    @Test
    public void testDrawElement() {
        when(rock.getPosition()).thenReturn(new Position(5, 5));

        viewer.drawElement(rock, gui);

        verify(gui).drawText(eq(new Position(5, 5)), eq("●"), eq("#888888"), eq("#D2B48C"));
    }

    @Test
    public void testDrawSpriteElement() {
        when(rock.getPosition()).thenReturn(new Position(2, 4));
        Position offset = new Position(10, 10);
        int spriteSize = 8;

        viewer.drawSpriteElement(rock, gui, offset);

        verify(gui).drawSprite(eq(new Position(26, 42)), eq("resources/island/rock/house_white_blue.png"));
    }
}
