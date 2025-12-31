package com.foralands.gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LanternaGUIFactoryTest {

    @Test
    void testFactoryInstantiation() {
        LanternaGUIFactory factory = new LanternaGUIFactory();
        assertNotNull(factory);
    }
}