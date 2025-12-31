package com.foralands.gui;

import com.foralands.model.Position;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.BasicTextImage;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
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
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(100, 50));
        gui = new LanternaGUI(screen);
    }

    @Test
    void testDimensions() {
        assertEquals(100, gui.getWidth());
        assertEquals(50, gui.getHeight());
    }

    @Test
    void testDrawingDelegation() throws IOException {
        gui.drawText(new Position(1, 1), "Test", "#FFFFFF");
        verify(screen, atLeastOnce()).setCharacter(anyInt(), anyInt(), any());

        gui.clear();
        verify(screen).clear();

        gui.refresh();
        verify(screen).refresh();

        gui.close();
        verify(screen).close();
    }

    @Test
    void testKeyMapping() throws IOException {
        List<TestEntry> testEntries = Arrays.asList(
                new TestEntry('w', GUI.ACTION.UP), new TestEntry('W', GUI.ACTION.UP),
                new TestEntry('a', GUI.ACTION.LEFT), new TestEntry('A', GUI.ACTION.LEFT),
                new TestEntry('s', GUI.ACTION.DOWN), new TestEntry('S', GUI.ACTION.DOWN),
                new TestEntry('d', GUI.ACTION.RIGHT), new TestEntry('D', GUI.ACTION.RIGHT),
                new TestEntry('i', GUI.ACTION.INVENTORY), new TestEntry('I', GUI.ACTION.INVENTORY),
                new TestEntry('p', GUI.ACTION.SHOP), new TestEntry('P', GUI.ACTION.SHOP),
                new TestEntry('h', GUI.ACTION.HEAL), new TestEntry('H', GUI.ACTION.HEAL),
                new TestEntry('b', GUI.ACTION.BUFF), new TestEntry('B', GUI.ACTION.BUFF),
                new TestEntry('q', GUI.ACTION.TOGGLE_QUESTS), new TestEntry('Q', GUI.ACTION.TOGGLE_QUESTS),
                new TestEntry(' ', GUI.ACTION.ATTACK));

        for (TestEntry entry : testEntries) {
            mockKeyInput(entry.character, KeyType.Character);
            assertEquals(entry.expectedAction, gui.getNextAction(), "Failed for input: " + entry.character);
            Mockito.reset(screen); // Reset mock for next iteration
        }
    }

    @Test
    void testSpecialKeys() throws IOException {
        List<SpecialKeyEntry> testEntries = Arrays.asList(
                new SpecialKeyEntry(KeyType.ArrowUp, GUI.ACTION.UP),
                new SpecialKeyEntry(KeyType.ArrowDown, GUI.ACTION.DOWN),
                new SpecialKeyEntry(KeyType.ArrowLeft, GUI.ACTION.LEFT),
                new SpecialKeyEntry(KeyType.ArrowRight, GUI.ACTION.RIGHT),
                new SpecialKeyEntry(KeyType.Enter, GUI.ACTION.SELECT),
                new SpecialKeyEntry(KeyType.Tab, GUI.ACTION.TOGGLE_QUESTS),
                new SpecialKeyEntry(KeyType.Escape, GUI.ACTION.QUIT),
                new SpecialKeyEntry(KeyType.EOF, GUI.ACTION.QUIT));

        for (SpecialKeyEntry entry : testEntries) {
            mockKeyInput(null, entry.keyType);
            assertEquals(entry.action, gui.getNextAction(), "Failed for key type: " + entry.keyType);
            Mockito.reset(screen);
        }
    }

    @Test
    void testIgnoredKeys() throws IOException {
        List<KeyType> ignoredKeys = Arrays.asList(
                KeyType.F1, KeyType.Backspace, KeyType.Delete, KeyType.Home,
                KeyType.End, KeyType.PageUp, KeyType.PageDown, KeyType.Insert, KeyType.Unknown);

        for (KeyType type : ignoredKeys) {
            mockKeyInput(null, type);
            assertEquals(GUI.ACTION.NONE, gui.getNextAction(), "Failed for key type: " + type);
            Mockito.reset(screen);
        }
    }

    @Test
    void testDrawImage() {
        LanternaGUIImage image = mock(LanternaGUIImage.class);
        BasicTextImage basicImage = new BasicTextImage(new TerminalSize(2, 2));
        when(image.getTextImage()).thenReturn(basicImage);

        gui.drawImage(new Position(0, 0), image);
        verify(tg, atLeastOnce()).drawImage(any(), any());
    }

    @Test
    void testLoadImageCaching() {
        GUIImage img1 = gui.loadImage("resources/portal.png");
        GUIImage img2 = gui.loadImage("resources/portal.png");
        assertNotNull(img1);
        assertSame(img1, img2);
    }

    // Helper method
    private void mockKeyInput(Character c, KeyType type) throws IOException {
        KeyStroke ks = mock(KeyStroke.class);
        when(ks.getKeyType()).thenReturn(type);
        if (c != null) {
            when(ks.getCharacter()).thenReturn(c);
        }
        when(screen.pollInput()).thenReturn(ks).thenReturn(null);
    }

    // Simple container classes for test data
    private static class TestEntry {
        Character character;
        GUI.ACTION expectedAction;

        TestEntry(Character c, GUI.ACTION a) {
            this.character = c;
            this.expectedAction = a;
        }
    }

    private static class SpecialKeyEntry {
        KeyType keyType;
        GUI.ACTION action;

        SpecialKeyEntry(KeyType k, GUI.ACTION a) {
            this.keyType = k;
            this.action = a;
        }
    }
}
