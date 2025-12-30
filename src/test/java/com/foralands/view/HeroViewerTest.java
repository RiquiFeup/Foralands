package com.foralands.view;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;
import com.foralands.view.elements.HeroViewer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class HeroViewerTest {

    private Hero hero;
    private HeroViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        hero = new Hero(5, 7);
        viewer = new HeroViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawHero() {
        viewer.drawSpriteElement(hero, gui, "island", new Position(0, 0), true);

        verify(gui, times(1)).drawSprite(new Position(40, 56), "resources/island/hero/player_up.png");
    }
}
