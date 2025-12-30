package com.foralands.view.menu;

import com.foralands.model.Position;
import com.foralands.model.menu.DeathMenu;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class DeathMenuViewerTest extends MenuViewerTest<DeathMenu> {

    @Override
    protected DeathMenu createMenu() {
        DeathMenu menu = mock(DeathMenu.class);
        when(menu.getTitle()).thenReturn("Game Over");
        when(menu.getNumberEntries()).thenReturn(0);
        return menu;
    }

    @Override
    protected MenuViewer<DeathMenu> createViewer(DeathMenu menu) {
        return new DeathMenuViewer(menu);
    }

    @Test
    public void testDrawTitle() {
        viewer.drawElements(gui);
        verify(gui).drawBigText(eq(new Position(290, 220)), eq("Game Over"), eq("#FF0000"));
    }
}
