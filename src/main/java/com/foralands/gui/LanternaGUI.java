package com.foralands.gui;

import com.foralands.model.Position;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class LanternaGUI implements GUI {

    private final Screen screen;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        Terminal terminal = createTerminal(width, height);
        this.screen = createScreen(terminal);
    }

    private Terminal createTerminal(int width, int height) throws IOException {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setInitialTerminalSize(new TerminalSize(width, height));
        return factory.createTerminal();
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }
    @Override
    public int getWidth() {
        return screen.getTerminalSize().getColumns();
    }

    @Override
    public int getHeight() {
        return screen.getTerminalSize().getRows();
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke key = screen.pollInput();
        KeyType type;
        Character chr;

        if (key == null)
            return ACTION.NONE;

        type = key.getKeyType();

        if (type == null)
            return ACTION.NONE;
        if (type == KeyType.Escape)
            return ACTION.QUIT;
        if (type == KeyType.Enter)
            return ACTION.SELECT;
        if (type != KeyType.Character)
            return ACTION.NONE;

        chr = key.getCharacter();
        chr = Character.toLowerCase(chr);

        if (chr == 'w')
            return ACTION.UP;
        if (chr == 'a')
            return ACTION.LEFT;
        if (chr == 's')
            return ACTION.DOWN;
        if (chr == 'd')
            return ACTION.RIGHT;
        if (chr == ' ')
            return ACTION.ATTACK;
        if (chr == 'i')
            return ACTION.INVENTORY;
        if (chr == 'p')
            return ACTION.SHOP;
        if (chr == 'h')
            return ACTION.HEAL;
        if (chr == 'j')
            return ACTION.BUFF;
        if (chr == 'q')
            return ACTION.TOGGLE_QUESTS;

        return ACTION.NONE;
    }

    @Override
    public void drawText(Position position, String text, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(position.getX(), position.getY(), text);
    }

    @Override
    public void drawText(Position position, String text, String color, String backgroundColor) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));
        tg.putString(position.getX(), position.getY(), text);
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public void drawRectangle(Position position, int width, int height, String color, char character) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString(color));

        tg.fillRectangle(
                new TerminalPosition(position.getX(), position.getY()),
                new TerminalSize(width, height),
                character);
    }
}
