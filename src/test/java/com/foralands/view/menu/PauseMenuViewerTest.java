package com.foralands.view.menu;

import com.foralands.model.Position;
import com.foralands.model.menu.PauseMenu;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class PauseMenuViewerTest extends MenuViewerTest<PauseMenu> {

    @Override
    protected PauseMenu createMenu() {
        PauseMenu menu = mock(PauseMenu.class);
        when(menu.getTitle()).thenReturn("Pause");
        when(menu.getNumberEntries()).thenReturn(0);
        return menu;
    }

    @Override
    protected MenuViewer<PauseMenu> createViewer(PauseMenu menu) {
        return new PauseMenuViewer(menu);
    }

    @Test
    public void testDrawTitle() {
        viewer.drawElements(gui);
        verify(gui).drawBigText(eq(new Position(350, 120)), eq("Pause"), eq("#FFFFFF"));
    }
}
