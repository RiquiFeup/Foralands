package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.RulesMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class RulesMenuViewerTest {

    private RulesMenuViewer viewer;
    private GUI gui;
    private RulesMenu menu;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(RulesMenu.class);
        gui = Mockito.mock(GUI.class);
        viewer = new RulesMenuViewer(menu);

        
        when(gui.getWidth()).thenReturn(800);
        when(gui.getHeight()).thenReturn(600);
    }

    @Test
    public void testConstructor() {
        assertNotNull(viewer);
        assertEquals(menu, viewer.getModel());
    }

    @Test
    public void testDrawElementsDrawsBackground() {
        viewer.drawElements(gui);

        
        verify(gui).drawRectangle(any(Position.class), eq(800), eq(600), eq("#000000"), eq(' '));
    }

    @Test
    public void testDrawElementsDrawsTitle() {
        viewer.drawElements(gui);

        
        verify(gui).drawBigText(any(Position.class), contains("RULES"), eq("#00FF00"));
    }

    @Test
    public void testDrawElementsDrawsObjectiveSection() {
        viewer.drawElements(gui);

        
        verify(gui).drawText(any(Position.class), eq("OBJECTIVE:"), eq("#FFFF00"), eq("#000000"));
        verify(gui).drawText(any(Position.class), contains("Gather resources"), eq("#CCCCCC"), eq("#000000"));
        verify(gui).drawText(any(Position.class), contains("Complete quests"), eq("#CCCCCC"), eq("#000000"));
    }

    @Test
    public void testDrawElementsDrawsControlsSection() {
        viewer.drawElements(gui);

        
        verify(gui).drawText(any(Position.class), eq("CONTROLS:"), eq("#FFFF00"), eq("#000000"));
    }

    @Test
    public void testDrawElementsDrawsKeyBindings() {
        viewer.drawElements(gui);

        
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[WASD]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[SPACE]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[I]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[P]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[Q]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[H/B]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[ENTER]"), eq("#FFD700"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), contains("[ESC]"), eq("#FFD700"), eq("#000000"));
    }

    @Test
    public void testDrawElementsDrawsKeyDescriptions() {
        viewer.drawElements(gui);

        
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Move"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Attack"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Inventory"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Shop"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Quests"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Potions"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Interact"), eq("#FFFFFF"), eq("#000000"));
        verify(gui, atLeastOnce()).drawText(any(Position.class), eq("Back"), eq("#FFFFFF"), eq("#000000"));
    }

    @Test
    public void testDrawElementsDrawsFooter() {
        viewer.drawElements(gui);

        
        verify(gui).drawText(any(Position.class), contains("Press [ESC] to return"), eq("#666666"));
    }

    @Test
    public void testDrawElementsWithDifferentScreenSize() {
        when(gui.getWidth()).thenReturn(1024);
        when(gui.getHeight()).thenReturn(768);

        viewer.drawElements(gui);

        
        verify(gui).drawRectangle(any(Position.class), eq(1024), eq(768), eq("#000000"), eq(' '));
    }

    @Test
    public void testDrawElementsCallsMultipleDrawMethods() {
        viewer.drawElements(gui);

        
        verify(gui, atLeastOnce()).drawRectangle(any(), anyInt(), anyInt(), anyString(), anyChar());
        verify(gui, atLeastOnce()).drawBigText(any(), anyString(), anyString());
        verify(gui, atLeast(10)).drawText(any(), anyString(), anyString(), anyString());
    }
}
