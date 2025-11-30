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
        screen = mock(Screen.class);
        tg = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(tg);

        gui = new LanternaGUI(screen);
    }

    // ------------------------------
    // drawText()
    // ------------------------------
    @Test
    void drawText() {
        gui.drawText(new Position(1, 1), "Hello World", "#336699");

        verify(tg, times(1))
                .setForegroundColor(TextColor.Factory.fromString("#336699"));
        verify(tg, times(1))
                .putString(1, 1, "Hello World");
    }

    // ------------------------------
    // drawRectangle()
    // ------------------------------
    @Test
    void drawRectangle() {
        gui.drawRectangle(new Position(2, 3), 5, 4, "#AABBCC", '*');

        verify(tg, times(1))
                .setBackgroundColor(TextColor.Factory.fromString("#AABBCC"));
        verify(tg, times(1))
                .fillRectangle(
                        new TerminalPosition(2, 3),
                        new TerminalSize(5, 4),
                        '*'
                );
    }

    // ------------------------------
    // getNextAction()
    // ------------------------------
    @Test
    void getNextAction_WASD() throws IOException {
        KeyStroke ks = mock(KeyStroke.class);
        when(ks.getKeyType()).thenReturn(KeyType.Character);
        when(screen.pollInput()).thenReturn(ks);

        when(ks.getCharacter()).thenReturn('w');
        assertEquals(GUI.ACTION.UP, gui.getNextAction());

        when(ks.getCharacter()).thenReturn('a');
        assertEquals(GUI.ACTION.LEFT, gui.getNextAction());

        when(ks.getCharacter()).thenReturn('s');
        assertEquals(GUI.ACTION.DOWN, gui.getNextAction());

        when(ks.getCharacter()).thenReturn('d');
        assertEquals(GUI.ACTION.RIGHT, gui.getNextAction());
    }

    @Test
    void getNextAction_EscapeEnter() throws IOException {
        KeyStroke ks = mock(KeyStroke.class);
        when(screen.pollInput()).thenReturn(ks);

        when(ks.getKeyType()).thenReturn(KeyType.Escape);
        assertEquals(GUI.ACTION.QUIT, gui.getNextAction());

        when(ks.getKeyType()).thenReturn(KeyType.Enter);
        assertEquals(GUI.ACTION.SELECT, gui.getNextAction());
    }

    @Test
    void getNextAction_NoneCases() throws IOException {
        when(screen.pollInput()).thenReturn(null);
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());

        KeyStroke ks = mock(KeyStroke.class);
        when(screen.pollInput()).thenReturn(ks);

        when(ks.getKeyType()).thenReturn(KeyType.Backspace); // not handled
        assertEquals(GUI.ACTION.NONE, gui.getNextAction());
    }

    // ------------------------------
    // clear/refresh/close
    // ------------------------------
    @Test
    void clear() {
        gui.clear();
        verify(screen, times(1)).clear();
    }

    @Test
    void refresh() throws IOException {
        gui.refresh();
        verify(screen, times(1)).refresh();
    }

    @Test
    void close() throws IOException {
        gui.close();
        verify(screen, times(1)).close();
    }
}