package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.InventoryMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class InventoryViewerTest {

    private InventoryMenu menu;
    private InventoryViewer viewer;
    private GUI gui;

    @BeforeEach
    public void setUp() {
        menu = mock(InventoryMenu.class);
        viewer = new InventoryViewer(menu);
        gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(800);
        when(gui.getHeight()).thenReturn(600);
    }

    @Test
    public void testDrawElements() {
        when(menu.getNumberEntries()).thenReturn(1);
        when(menu.getEntry(0)).thenReturn(new Entry("Potion"));
        when(menu.isSelected(0)).thenReturn(true);

        viewer.drawElements(gui);

        verify(gui).drawRectangle(eq(new Position(250, 200)), eq(300), eq(200), eq("#222222"), anyChar());

        verify(gui).drawText(eq(new Position(260, 210)), eq("--- INVENTORY ---"), eq("#FFFFFF"), eq("#000000"));

        verify(gui).drawText(eq(new Position(270, 240)), eq("> Potion"), eq("#FFD700"), eq("#222222"));

        verify(gui).drawText(eq(new Position(260, 380)), anyString(), eq("#AAAAAA"), eq("#222222"));
    }
}
