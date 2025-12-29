package com.foralands.gui;

public interface GUIImage {
    int getWidth();
    int getHeight();
    void setPixel(int x, int y, String color);
    boolean hasTransparency();
}