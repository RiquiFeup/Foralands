package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;


class GameViewerTest {

    private GameViewer viewer;
    private GUI gui;
    private Island island;
    private IslandViewer islandViewer;


    @BeforeEach
    void setUp() {
        island = Mockito.mock(Island.class);
        gui = Mockito.mock(GUI.class);
        islandViewer = Mockito.mock(IslandViewer.class);

        when(island.getTrees()).thenReturn(Collections.emptyList());
        when(island.getHero()).thenReturn(new Hero(0,0));

        viewer = new GameViewer(island, islandViewer);
    }

    @Test
    void drawElementsTest() throws IOException {
        viewer.draw(gui);
        verify(islandViewer, times(1)).drawIsland(island, gui);
    }
}