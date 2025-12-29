package com.foralands.gui;

import com.foralands.model.Position;
import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawText(Position position, String text, String color);

    void drawText(Position position, String text, String color, String backgroundColor);

    void drawBigText(Position position, String text, String color);

    void drawCenteredText(int y, String text, String color);

    void drawRightAligned(int y, String text, String color);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    void drawRectangle(Position position, int width, int height, String color, char character);

    void drawSprite(Position position, String spritePath);

    int getWidth();

    int getHeight();

    enum ACTION {
        UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT, ATTACK, INVENTORY, SHOP, HEAL, BUFF, TOGGLE_QUESTS
    }
}