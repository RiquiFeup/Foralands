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

        viewer.drawSpriteElement(tree, gui, new Position(0, 0));

        verify(gui, times(1)).drawSprite(new Position(80, 80), "resources/island/tree/tree_pine_green.png");
    }
}