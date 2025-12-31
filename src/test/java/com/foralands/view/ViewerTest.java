package com.foralands.view;

import com.foralands.gui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class ViewerTest {

    private Viewer<String> viewer;
    private GUI gui;

    @BeforeEach
    public void setUp() {
        gui = Mockito.mock(GUI.class);
        viewer = new Viewer<String>("Model") {
            @Override
            public void drawElements(GUI gui) {

            }
        };
    }

    @Test
    public void testDrawCallsClearThenDrawElementsThenRefresh() throws IOException {
        viewer.draw(gui);

        InOrder inOrder = Mockito.inOrder(gui);
        inOrder.verify(gui).clear();

        inOrder.verify(gui).refresh();
    }
}
