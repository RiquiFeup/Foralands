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
    void getNextActionUP() throws IOException {
        KeyStroke keyStroke = new KeyStroke('w', false, false);
        when(screen.pollInput()).thenReturn(keyStroke);

        assertEquals(GUI.ACTION.UP, gui.getNextAction());
    }

    @Test
    void getNextActionQUIT() throws IOException {
        KeyStroke keyStroke = new KeyStroke(KeyType.Escape);
        when(screen.pollInput()).thenReturn(keyStroke);

        assertEquals(GUI.ACTION.QUIT, gui.getNextAction());
    }
}