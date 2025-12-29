package com.foralands.gui;

import com.foralands.model.Position;
import java.io.IOException;

public interface GUI {
    GUIImage createOffScreenImage(int width, int height);
    GUIImage loadImage(String path);
    void drawImage(Position position, GUIImage image);
    void drawSprite(Position position, String spritePath);

    void drawText(Position position, String text, String color);
    void drawText(Position position, String text, String color, String backgroundColor);
    void drawBigText(Position position, String text, String color);
    void drawCenteredText(int y, String text, String color);
    void drawRightAligned(int y, String text, String color);
    void drawRectangle(Position position, int width, int height, String color, char character);

    ACTION getNextAction() throws IOException;
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    int getWidth();
    int getHeight();

    enum ACTION {
        UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT, ATTACK, INVENTORY, SHOP, HEAL, BUFF, TOGGLE_QUESTS
    }
}