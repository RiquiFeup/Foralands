package com.foralands.view.menu;

import com.foralands.model.Position;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.MainMenu;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class MainMenuViewerTest extends MenuViewerTest<MainMenu> {

    @Override
    protected MainMenu createMenu() {
        MainMenu menu = mock(MainMenu.class);
        when(menu.getTitle()).thenReturn("Main Menu");
        when(menu.getNumberEntries()).thenReturn(0);
        return menu;
    }

    @Override
    protected MenuViewer<MainMenu> createViewer(MainMenu menu) {
        return new MainMenuViewer(menu);
    }

    @Test
    public void testDrawTitle() {
        viewer.drawElements(gui);

        verify(gui).drawBigText(eq(new Position(170, 50)), eq("Main Menu"), eq("#FFFF00"));
    }

    @Test
    public void testDrawEntries() {
        when(menu.getNumberEntries()).thenReturn(2);
        when(menu.getEntry(0)).thenReturn(new Entry("Play"));
        when(menu.getEntry(1)).thenReturn(new Entry("Exit"));

        when(menu.isSelected(0)).thenReturn(true);
        when(menu.isSelected(1)).thenReturn(false);

        viewer.drawElements(gui);

        verify(gui).drawBigText(any(Position.class), eq("> Play"), eq("#FFD700"));

        verify(gui).drawBigText(any(Position.class), eq("Exit"), eq("#FFFFFF"));
    }
}
