package com.foralands.gui;

import com.foralands.model.Position;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

public class LanternaGUI implements GUI {

    private final Screen screen;
    private final Map<String, BufferedImage> spriteCache = new HashMap<>();
    private final Map<String, TextCharacter[][]> charSpriteCache = new HashMap<>();
    private final Map<String, TextCharacter[][]> textCache = new HashMap<>();

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        Terminal terminal = createTerminal(width, height);
        this.screen = createScreen(terminal);
    }

    private Terminal createTerminal(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setInitialTerminalSize(new TerminalSize(width, height));
        Font font = new Font("Monospaced", Font.PLAIN, 3);
        factory.setTerminalEmulatorFontConfiguration(
                com.googlecode.lanterna.terminal.swing.SwingTerminalFontConfiguration.newInstance(font));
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
    public ACTION getNextAction() throws IOException {
        KeyStroke key = screen.pollInput();
        if (key == null)
            return ACTION.NONE;

        KeyStroke current;
        while ((current = screen.pollInput()) != null) {
            if (current.getKeyType() == KeyType.EOF || current.getKeyType() == KeyType.Escape) {
                return ACTION.QUIT;
            }
            key = current;
        }
        return processKey(key);
    }

    private ACTION processKey(KeyStroke key) {
        if (key == null)
            return ACTION.NONE;
        KeyType type = key.getKeyType();

        if (type == KeyType.EOF || type == KeyType.Escape)
            return ACTION.QUIT;
        if (type == KeyType.ArrowUp)
            return ACTION.UP;
        if (type == KeyType.ArrowRight)
            return ACTION.RIGHT;
        if (type == KeyType.ArrowDown)
            return ACTION.DOWN;
        if (type == KeyType.ArrowLeft)
            return ACTION.LEFT;
        if (type == KeyType.Enter)
            return ACTION.SELECT;
        if (type == KeyType.Tab)
            return ACTION.TOGGLE_QUESTS;

        if (type == KeyType.Character) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'w')
                return ACTION.UP;
            if (c == 'd')
                return ACTION.RIGHT;
            if (c == 's')
                return ACTION.DOWN;
            if (c == 'a')
                return ACTION.LEFT;
            if (c == ' ')
                return ACTION.ATTACK;
            if (c == 'i')
                return ACTION.INVENTORY;
            if (c == 'p')
                return ACTION.SHOP;
            if (c == 'h')
                return ACTION.HEAL;
            if (c == 'j')
                return ACTION.BUFF;
            if (c == 'q' || c == 't')
                return ACTION.TOGGLE_QUESTS;
        }
        return ACTION.NONE;
    }


    @Override
    public void drawCenteredText(int y, String text, String color) {
        int charWidth = 7;
        int x = (getWidth() / 2) - ((text.length() * charWidth) / 2);
        drawText(new Position(x, y), text, color);
    }

    @Override
    public void drawRightAligned(int y, String text, String color) {
        int charWidth = 7;
        int x = getWidth() - (text.length() * charWidth) - 20;
        drawText(new Position(x, y), text, color);
    }

    private void drawTextCached(Position position, String text, String color, int fontSize) {
        String key = text + ":" + color + ":" + fontSize;
        TextCharacter[][] chars = textCache.get(key);

        if (chars == null) {
            BufferedImage temp = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = temp.createGraphics();
            java.awt.Font font = new java.awt.Font("Monospaced", java.awt.Font.BOLD, fontSize);
            g2d.setFont(font);
            FontMetrics fm = g2d.getFontMetrics();
            int width = fm.stringWidth(text);
            int height = fm.getHeight();
            g2d.dispose();
            if (width <= 0)
                return;
            BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            g2d = img.createGraphics();
            g2d.setFont(font);
            g2d.setColor(java.awt.Color.WHITE);
            g2d.drawString(text, 0, fm.getAscent());
            g2d.dispose();
            TextColor textColor = TextColor.Factory.fromString(color);
            chars = new TextCharacter[width][height];
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    int pixel = img.getRGB(x, y);
                    if (((pixel >> 24) & 0xff) > 128) {
                        try {
                            chars[x][y] = new TextCharacter(' ', textColor, textColor);
                        } catch (Exception e) {
                        }
                    }
                }
            }
            textCache.put(key, chars);
        }
        blitToScreen(position, chars);
    }

    @Override
    public void drawSprite(Position position, String spritePath) {
        try {
            int TARGET_SIZE = 12;
            TextCharacter[][] cached = charSpriteCache.get(spritePath);
            if (cached == null) {
                BufferedImage image = spriteCache.get(spritePath);
                if (image == null) {
                    InputStream is = getClass().getClassLoader().getResourceAsStream(spritePath);
                    if (is == null)
                        return;
                    image = ImageIO.read(is);
                    is.close();
                    spriteCache.put(spritePath, image);
                }
                Image tmp = image.getScaledInstance(TARGET_SIZE, TARGET_SIZE, Image.SCALE_SMOOTH);
                BufferedImage scaled = new BufferedImage(TARGET_SIZE, TARGET_SIZE, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = scaled.createGraphics();
                g2d.drawImage(tmp, 0, 0, null);
                g2d.dispose();
                cached = new TextCharacter[TARGET_SIZE][TARGET_SIZE];
                for (int x = 0; x < TARGET_SIZE; x++) {
                    for (int y = 0; y < TARGET_SIZE; y++) {
                        int a = scaled.getRGB(x, y);
                        if (((a >> 24) & 0xff) > 128) {
                            int red = (a >> 16) & 255;
                            int green = (a >> 8) & 255;
                            int blue = a & 255;
                            cached[x][y] = new TextCharacter(' ', new TextColor.RGB(red, green, blue),
                                    new TextColor.RGB(red, green, blue));
                        }
                    }
                }
                charSpriteCache.put(spritePath, cached);
            }
            blitToScreen(position, cached);
        } catch (Exception e) {
        }
    }

    private void blitToScreen(Position pos, TextCharacter[][] data) {
        int startX = pos.getX();
        int startY = pos.getY();
        int screenW = screen.getTerminalSize().getColumns();
        int screenH = screen.getTerminalSize().getRows();

        for (int x = 0; x < data.length; x++) {
            for (int y = 0; y < data[0].length; y++) {
                if (data[x][y] != null) {
                    int finalX = startX + x;
                    int finalY = startY + y;
                    if (finalX >= 0 && finalX < screenW && finalY >= 0 && finalY < screenH) {
                        screen.setCharacter(finalX, finalY, data[x][y]);
                    }
                }
            }
        }
    }

    @Override
    public void drawText(Position p, String t, String c) {
        drawTextCached(p, t, c, 12);
    }

    @Override
    public void drawText(Position p, String t, String c, String bg) {
        drawTextCached(p, t, c, 12);
    }

    @Override
    public void drawBigText(Position p, String t, String c) {
        drawTextCached(p, t, c, 20);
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
    public int getWidth() {
        return screen.getTerminalSize().getColumns();
    }

    @Override
    public int getHeight() {
        return screen.getTerminalSize().getRows();
    }

    @Override
    public void drawRectangle(Position position, int width, int height, String color, char character) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString(color));
        tg.fillRectangle(new TerminalPosition(position.getX(), position.getY()), new TerminalSize(width, height),
                character);
    }
}