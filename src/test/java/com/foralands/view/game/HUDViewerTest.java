package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.items.Equipment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class HUDViewerTest {

    private HUDViewer viewer;
    private GUI gui;
    private Hero hero;

    @BeforeEach
    public void setUp() {
        viewer = new HUDViewer();
        gui = Mockito.mock(GUI.class);
        hero = Mockito.mock(Hero.class);
    }

    @Test
    public void testDrawWithWeapon() {
        when(gui.getHeight()).thenReturn(300);
        when(gui.getWidth()).thenReturn(400);
        when(hero.getGameStartTime()).thenReturn(System.currentTimeMillis());
        when(hero.getHealth()).thenReturn(100);

        Equipment equipment = Mockito.mock(Equipment.class);
        when(equipment.getName()).thenReturn("Sword");
        when(hero.getEquipped()).thenReturn(equipment);

        viewer.draw(hero, gui, "#FFFFFF", "#000000");

        int Y_POS = 300 - 15;

        verify(gui).drawText(eq(new Position(10, 265)), contains("Time:"), eq("#FFFFFF"), eq("#000000"));

        verify(gui).drawRectangle(eq(new Position(0, 280)), eq(400), eq(1), eq("#333333"), eq('-'));

        verify(gui).drawText(eq(new Position(10, 285)), eq("HP:100"), eq("#FF0000"), eq("#000000"));

        verify(gui).drawText(eq(new Position(120, 285)), eq("Weapon:Sword"), eq("#FFFF00"), eq("#000000"));

        int helpX = 400 - 210;
        verify(gui).drawText(eq(new Position(190, 285)), eq("[I]Inv [Q]Quest [Esc]Pause"), eq("#00FF00"),
                eq("#000000"));
    }

    @Test
    public void testDrawWithoutWeapon() {
        when(gui.getHeight()).thenReturn(300);
        when(gui.getWidth()).thenReturn(400);
        when(hero.getGameStartTime()).thenReturn(System.currentTimeMillis() - 65000);
        when(hero.getHealth()).thenReturn(50);
        when(hero.getEquipped()).thenReturn(null);

        viewer.draw(hero, gui, "#FFFFFF", "#000000");

        int Y_POS = 285;

        verify(gui).drawText(eq(new Position(10, 265)), contains("Time:01:05"), eq("#FFFFFF"), eq("#000000"));

        verify(gui).drawText(eq(new Position(120, 285)), eq("Weapon:Fists"), eq("#AAAAAA"), eq("#000000"));
    }
}
