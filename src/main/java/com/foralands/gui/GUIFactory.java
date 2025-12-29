package com.foralands.gui;

import java.io.IOException;
import java.awt.FontFormatException;
import java.net.URISyntaxException;

public interface GUIFactory {
    GUI createGUI() throws IOException, FontFormatException, URISyntaxException;
}