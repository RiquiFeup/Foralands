package com.foralands.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.BasicTextImage;
import com.googlecode.lanterna.graphics.TextImage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class LanternaGUIImage implements GUIImage {
    private final TextImage textImage;
    private final boolean hasTransparency;

    public LanternaGUIImage(int width, int height) {
        this.textImage = new BasicTextImage(new TerminalSize(width, height));
        this.hasTransparency = false;
    }

    public LanternaGUIImage(String spritePath) {
        TextImage tempImage = null;
        boolean tempTrans = false;

        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream(spritePath);
            if (is == null && spritePath.startsWith("/")) {
                is = getClass().getClassLoader().getResourceAsStream(spritePath.substring(1));
            }

            if (is != null) {
                BufferedImage img = ImageIO.read(is);
                is.close();

                int w = img.getWidth();
                int h = img.getHeight();


                tempImage = new BasicTextImage(new TerminalSize(w, h));

                for (int x = 0; x < w; x++) {
                    for (int y = 0; y < h; y++) {
                        int pixel = img.getRGB(x, y);
                        int alpha = (pixel >> 24) & 0xff;

                        int red = (pixel >> 16) & 0xff;
                        int green = (pixel >> 8) & 0xff;
                        int blue = pixel & 0xff;

                        boolean isMagicPink = (red == 255 && green == 0 && blue == 255);

                        if (alpha == 0 || isMagicPink) {
                            tempTrans = true;
                            tempImage.setCharacterAt(x, y, TextCharacter.fromCharacter(' ', TextColor.ANSI.DEFAULT, null)[0]);
                        } else {
                            TextColor color = new TextColor.RGB(red, green, blue);
                            tempImage.setCharacterAt(x, y, TextCharacter.fromCharacter(' ', color, color)[0]);
                        }
                    }
                }
            } else {
                tempImage = new BasicTextImage(new TerminalSize(1, 1));
            }
        } catch (Exception e) {
            tempImage = new BasicTextImage(new TerminalSize(1, 1));
        }

        this.textImage = tempImage;
        this.hasTransparency = tempTrans;
    }

    public TextImage getTextImage() { return textImage; }
    @Override public int getWidth() { return textImage.getSize().getColumns(); }
    @Override public int getHeight() { return textImage.getSize().getRows(); }
    @Override public boolean hasTransparency() { return hasTransparency; }

    @Override
    public void setPixel(int x, int y, String color) {
        TextColor c = TextColor.Factory.fromString(color);
        textImage.setCharacterAt(x, y, TextCharacter.fromCharacter(' ', c, c)[0]);
    }
}