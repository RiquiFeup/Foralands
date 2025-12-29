package com.foralands.gui;

import com.foralands.model.Position;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.graphics.TextImage;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LanternaGUI implements GUI {

    private final Screen screen;
    private final TextGraphics tg;
    private final Map<String, GUIImage> imageCache = new HashMap<>();
    private final Map<String, TextCharacter[][]> textCache = new HashMap<>();

    public LanternaGUI(Screen screen) {
        this.screen = screen;
        this.tg = screen.newTextGraphics();
    }

    @Override
    public GUIImage createOffScreenImage(int width, int height) {
        return new LanternaGUIImage(width, height);
    }

    @Override
    public GUIImage loadImage(String path) {
        if (!imageCache.containsKey(path)) {
            imageCache.put(path, new LanternaGUIImage(path));
        }
        return imageCache.get(path);
    }

    @Override
    public void drawImage(Position position, GUIImage image) {
        if (image instanceof LanternaGUIImage lanternaImage) {
            TextImage textImg = lanternaImage.getTextImage();
            if (!lanternaImage.hasTransparency()) {
                tg.drawImage(new TerminalPosition(position.getX(), position.getY()), textImg);
            } else {
                TerminalSize size = textImg.getSize();
                int startX = position.getX();
                int startY = position.getY();
                int screenW = screen.getTerminalSize().getColumns();
                int screenH = screen.getTerminalSize().getRows();

                for (int x = 0; x < size.getColumns(); x++) {
                    for (int y = 0; y < size.getRows(); y++) {
                        TextCharacter tc = textImg.getCharacterAt(x, y);
                        if (tc.getBackgroundColor() == null || tc.getBackgroundColor() == TextColor.ANSI.DEFAULT) continue;

                        int finalX = startX + x;
                        int finalY = startY + y;
                        if (finalX >= 0 && finalX < screenW && finalY >= 0 && finalY < screenH) {
                            screen.setCharacter(finalX, finalY, tc);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void drawSprite(Position position, String spritePath) {
        Position fixedPos = new Position(position.getX(), position.getY() );
        drawImage(fixedPos, loadImage(spritePath));
    }

    @Override
    public void drawText(Position position, String text, String color) {
        drawTextCached(position, text, color, 14);
    }

    @Override
    public void drawText(Position position, String text, String color, String backgroundColor) {
        drawTextCached(position, text, color, 14);
    }

    @Override
    public void drawBigText(Position position, String text, String color) {
        drawTextCached(position, text, color, 30);
    }


    @Override
    public void drawCenteredText(int y, String text, String color) {
        int charApproxWidth = 7;
        int x = (getWidth() / 2) - ((text.length() * charApproxWidth) / 2);
        drawText(new Position(x, y), text, color);
    }

    @Override
    public void drawRightAligned(int y, String text, String color) {
        int charApproxWidth = 7;
        int x = getWidth() - (text.length() * charApproxWidth) - 40;
        if (x < 0) x = 10;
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

            if (width <= 0) return;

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
                        try { chars[x][y] = new TextCharacter(' ', textColor, textColor); } catch(Exception e){}
                    }
                }
            }
            textCache.put(key, chars);
        }

        int startX = position.getX();
        int startY = position.getY();
        for (int x = 0; x < chars.length; x++) {
            for (int y = 0; y < chars[0].length; y++) {
                if (chars[x][y] != null) {
                    screen.setCharacter(startX + x, startY + y, chars[x][y]);
                }
            }
        }
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke key = screen.pollInput();
        if (key == null) return ACTION.NONE;
        KeyStroke current;
        while ((current = screen.pollInput()) != null) {
            if (current.getKeyType() == KeyType.EOF || current.getKeyType() == KeyType.Escape) return ACTION.QUIT;
            key = current;
        }
        return processKey(key);
    }

    private ACTION processKey(KeyStroke key) {
        if (key == null) return ACTION.NONE;
        KeyType type = key.getKeyType();
        if (type == KeyType.EOF || type == KeyType.Escape) return ACTION.QUIT;
        if (type == KeyType.ArrowUp) return ACTION.UP;
        if (type == KeyType.ArrowRight) return ACTION.RIGHT;
        if (type == KeyType.ArrowDown) return ACTION.DOWN;
        if (type == KeyType.ArrowLeft) return ACTION.LEFT;
        if (type == KeyType.Enter) return ACTION.SELECT;
        if (type == KeyType.Tab) return ACTION.TOGGLE_QUESTS;
        if (type == KeyType.Character) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'w') return ACTION.UP;
            if (c == 'd') return ACTION.RIGHT;
            if (c == 's') return ACTION.DOWN;
            if (c == 'a') return ACTION.LEFT;
            if (c == ' ') return ACTION.ATTACK;
            if (c == 'i') return ACTION.INVENTORY;
            if (c == 'p') return ACTION.SHOP;
            if (c == 'h') return ACTION.HEAL;
            if (c == 'b') return ACTION.BUFF;
            if (c == 'q' || c == 't') return ACTION.TOGGLE_QUESTS;
        }
        return ACTION.NONE;
    }

    @Override public void clear() { screen.clear(); }
    @Override public void refresh() throws IOException { screen.refresh(); }
    @Override public void close() throws IOException { screen.close(); }
    @Override public int getWidth() { return screen.getTerminalSize().getColumns(); }
    @Override public int getHeight() { return screen.getTerminalSize().getRows(); }

    @Override
    public void drawRectangle(Position position, int width, int height, String color, char character) {
        TextGraphics rectTg = screen.newTextGraphics();
        rectTg.setBackgroundColor(TextColor.Factory.fromString(color));
        rectTg.fillRectangle(new TerminalPosition(position.getX(), position.getY()), new TerminalSize(width, height), character);
    }
}