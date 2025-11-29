package com.foralands.view;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Tree;
import com.foralands.view.elements.TreeViewer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class TreeViewerTest {
    private Tree tree;
    private TreeViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {

        tree = new Tree(10, 10);
        viewer = new TreeViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawTree() {

        viewer.drawElement(tree, gui);

        verify(gui, times(1)).drawText(new Position(10, 10), "♣", "#00FF00");
    }
}