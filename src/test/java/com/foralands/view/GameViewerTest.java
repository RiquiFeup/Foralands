package com.foralands.view;

import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.view.game.GameViewer;

import com.foralands.view.game.IslandViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.lang.reflect.Field;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class GameViewerTest {

    private GameViewer viewer;
    private GUI gui;
    private Island island;
    private IslandViewer islandViewerMock;

    @BeforeEach
    void setUp() throws Exception {
        island = Mockito.mock(Island.class);
        gui = Mockito.mock(GUI.class);

        viewer = new GameViewer(island);

        islandViewerMock = Mockito.mock(IslandViewer.class);

        Field islandViewerField = GameViewer.class.getDeclaredField("islandViewer");
        islandViewerField.setAccessible(true);
        islandViewerField.set(viewer, islandViewerMock);
    }

    @Test
    void drawElementsCallsIslandViewer() throws IOException {
        viewer.draw(gui);
        verify(islandViewerMock, times(1))
                .draw(island, gui);
    }
}
