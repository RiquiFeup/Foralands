package com.foralands.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFontConfiguration;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class LanternaGUIFactory {

    private static final int FONT_SIZE = 3;

    public GUI createGUI() throws IOException, FontFormatException, URISyntaxException {

        Font font = new Font("Monospaced", Font.PLAIN, FONT_SIZE);
        SwingTerminalFontConfiguration fontConfig = SwingTerminalFontConfiguration.newInstance(font);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle bounds = ge.getMaximumWindowBounds();


        FontMetrics fm = new Canvas().getFontMetrics(font);
        int charWidth = fm.charWidth('W');
        int charHeight = fm.getHeight();


        if (charWidth == 0) charWidth = 2;
        if (charHeight == 0) charHeight = 3;

        int cols = 500;
        int rows = 300;
        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(new TerminalSize(cols, rows))
                .setTerminalEmulatorFontConfiguration(fontConfig)
                .createTerminal();

        Screen screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        return new LanternaGUI(screen);
    }
}