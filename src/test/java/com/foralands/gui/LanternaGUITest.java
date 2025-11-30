package com.foralands.gui;

import com.foralands.model.Position;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class LanternaGUITest {

    private Screen screen;
    private LanternaGUI gui;
    private TextGraphics tg;

    @BeforeEach
    void setUp() {
        screen = Mockito.mock(Screen.class);
        tg = Mockito.mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(tg);

        gui = new LanternaGUI(screen);
    }

    @Test
    void drawText() {
        gui.drawText(new Position(1, 1), "Hello", "#336699");

        verify(tg, times(1)).setForegroundColor(TextColor.Factory.fromString("#336699"));
        verify(tg, times(1)).putString(1, 1, "Hello");
    }

    @Test
    void drawRectangle() {
        gui.drawRectangle(new Position(2, 2), 5, 5, "#FF0000", 'X');

        verify(tg, times(1)).setBackgroundColor(TextColor.Factory.fromString("#FF0000"));
        verify(tg, times(1)).fillRectangle(
                new TerminalPosition(2, 2),
                new TerminalSize(5, 5),
                'X'
        );
    }


    @Test
    void testClear() {
        gui.clear();
        verify(screen, times(1)).clear();
    }

    @Test
    void testRefresh() throws IOException {
        gui.refresh();
        verify(screen, times(1)).refresh();
    }

    @Test
    void testClose() throws IOException {
        gui.close();
        verify(screen, times(1)).close();
    }


    @Test
    void getNextAction_WASD() throws IOException {

        mockKey('w', KeyType.Character);
        assertEquals(GUI.ACTION.UP, gui.getNextAction());

        mockKey('a', KeyType.Character);
        assertEquals(GUI.ACTION.LEFT, gui.getNextAction());

        mockKey('s', KeyType.Character);
        assertEquals(GUI.ACTION.DOWN, gui.getNextAction());

        mockKey('d', KeyType.Character);
        assertEquals(GUI.ACTION.RIGHT, gui.getNextAction());
    }

    @Test
    void getNextAction_Special() throws IOException {
        // Quit
        mockKey(null, KeyType.Escape);
        assertEquals(GUI.ACTION.QUIT, gui.getNextAction());

    }

    @Test
    void getNextAction_None() throws IOException {

        when(screen.pollInput()).thenReturn(null);
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());

        mockKey('x', KeyType.Character);
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());
    }

    // Metodo auxiliar
    private void mockKey(Character c, KeyType type) throws IOException {
        KeyStroke ks = mock(KeyStroke.class);
        when(ks.getKeyType()).thenReturn(type);
        if (c != null) {
            when(ks.getCharacter()).thenReturn(c);
        }
        when(screen.pollInput()).thenReturn(ks);
    }
}