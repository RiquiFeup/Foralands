package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
import com.foralands.view.Viewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

class GameViewerTest {

    private GameViewer<Island> viewer;
    private GUI gui;
    private Island island;
    private Viewer<Island> worldViewer;

    @BeforeEach
    void setUp() {
        island = Mockito.mock(Island.class);
        gui = Mockito.mock(GUI.class);
        worldViewer = Mockito.mock(Viewer.class);

        when(island.getDestructibles()).thenReturn(Collections.emptyList());
        when(island.getHero()).thenReturn(new Hero(0, 0));

        viewer = new GameViewer<>(island, worldViewer);
    }

    @Test
    void drawElementsTest() throws IOException {
        viewer.draw(gui);
        verify(worldViewer, times(1)).draw(gui);
    }
}