package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;


public abstract class MenuViewerTest<T extends Menu> {

    protected T menu;
    protected MenuViewer<T> viewer;
    protected GUI gui;

    @BeforeEach
    public void setUp() {
        menu = createMenu();
        viewer = createViewer(menu);
        gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(800);
        when(gui.getHeight()).thenReturn(600);
    }

    protected abstract T createMenu();

    protected abstract MenuViewer<T> createViewer(T menu);

    @Test
    public void testDrawElements() {
        
        if (menu.getNumberEntries() > 0) {
            when(menu.getEntry(0)).thenReturn(new Entry("Test Entry"));
            when(menu.isSelected(0)).thenReturn(true);
        }

        viewer.drawElements(gui);

        verify(gui, atLeastOnce()).clear();
        verify(gui).drawRectangle(eq(new Position(0, 0)), eq(800), eq(600), anyString(), anyChar()); 
        
    }
}
