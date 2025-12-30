package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Portal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class PortalViewerTest {

    private PortalViewer viewer;
    private GUI gui;
    private Portal portal;

    @BeforeEach
    public void setUp() {
        viewer = new PortalViewer();
        gui = Mockito.mock(GUI.class);
        portal = Mockito.mock(Portal.class);
    }

    @Test
    public void testDrawElementDefaultOffset() {
        when(portal.getPosition()).thenReturn(new Position(10, 5));

        viewer.drawElement(portal, gui);

        verify(gui).drawText(eq(new Position(10, 5)), eq("O"), eq("#FF4500"), eq("#D2B48C"));
    }

    @Test
    public void testDrawElementWithOffset() {
        when(portal.getPosition()).thenReturn(new Position(10, 5));
        Position offset = new Position(2, 3);

        viewer.drawElement(portal, gui, offset);

        verify(gui).drawText(eq(new Position(12, 8)), eq("O"), eq("#FF4500"), eq("#D2B48C"));
    }

    @Test
    public void testDrawSpriteElement() {
        when(portal.getPosition()).thenReturn(new Position(2, 3));
        Position offset = new Position(5, 5);
        int spriteSize = 8;

        viewer.drawSpriteElement(portal, gui, offset);

        verify(gui).drawSprite(eq(new Position(21, 29)), eq("resources/portal.png"));
    }
}
