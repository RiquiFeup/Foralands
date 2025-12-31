package com.foralands.view.menu;

import com.foralands.model.Position;
import com.foralands.model.menu.WinMenu;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class WinMenuViewerTest extends MenuViewerTest<WinMenu> {

    @Override
    protected WinMenu createMenu() {
        WinMenu menu = mock(WinMenu.class);
        when(menu.getTitle()).thenReturn("You Win!");
        when(menu.getNumberEntries()).thenReturn(0);
        return menu;
    }

    @Override
    protected MenuViewer<WinMenu> createViewer(WinMenu menu) {
        return new WinMenuViewer(menu);
    }

    @Test
    public void testDrawTitle() {
        viewer.drawElements(gui);
        verify(gui).drawBigText(eq(new Position(258, 220)), eq("You Win!"), eq("#FFFF00"));
    }

    @Override
    @Test
    public void testDrawElements() {
        
        viewer.drawElements(gui);

        verify(gui, atLeastOnce()).clear();
        
        verify(gui).drawRectangle(eq(new Position(250, 200)), eq(300), eq(200), anyString(), anyChar());
    }
}
