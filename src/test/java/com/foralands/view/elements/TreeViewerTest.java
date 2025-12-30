package com.foralands.view.elements;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Tree;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class TreeViewerTest {

    private TreeViewer viewer;
    private GUI gui;
    private Tree tree;

    @BeforeEach
    public void setUp() {
        viewer = new TreeViewer();
        gui = Mockito.mock(GUI.class);
        tree = Mockito.mock(Tree.class);
    }

    @Test
    public void testDrawElement() {
        when(tree.getPosition()).thenReturn(new Position(7, 7));

        viewer.drawElement(tree, gui);

        verify(gui).drawText(eq(new Position(7, 7)), eq("♣"), eq("#128712"), eq("#D2B48C"));
    }

    @Test
    public void testDrawSpriteElement() {
        when(tree.getPosition()).thenReturn(new Position(3, 3));
        Position offset = new Position(0, 0);
        int spriteSize = 8;

        viewer.drawSpriteElement(tree, gui, offset);

        verify(gui).drawSprite(eq(new Position(24, 24)), eq("resources/island/tree/tree_pine_green.png"));
    }
}
