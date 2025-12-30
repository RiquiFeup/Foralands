package com.foralands.gui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextImage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LanternaGUIImageTest {

    @Test
    void testConstructorWithDimensions() {
        LanternaGUIImage img = new LanternaGUIImage(10, 5);
        assertEquals(10, img.getWidth());
        assertEquals(5, img.getHeight());
        assertFalse(img.hasTransparency());
        assertNotNull(img.getTextImage());
    }

    @Test
    void testSetPixel() {
        LanternaGUIImage img = new LanternaGUIImage(5, 5);
        img.setPixel(0, 0, "#FF0000");

        TextImage textImage = img.getTextImage();

        assertEquals(new TextColor.RGB(255, 0, 0), textImage.getCharacterAt(0, 0).getBackgroundColor());
    }

    @Test
    void testLoadImageFallback() {
        LanternaGUIImage img = new LanternaGUIImage("ficheiro_inexistente.png");

        assertEquals(1, img.getWidth());
        assertEquals(1, img.getHeight());
        assertFalse(img.hasTransparency());
    }
}