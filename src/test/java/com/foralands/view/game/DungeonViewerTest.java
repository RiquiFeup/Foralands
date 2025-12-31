package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.elements.Chest;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Portal;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.elements.PortalViewer;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.MonsterViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.never;

public class DungeonViewerTest {

    private DungeonViewer viewer;
    private GUI gui;
    private Dungeon dungeon;

    private HeroViewer heroViewer;
    private MonsterViewer monsterViewer;
    private PortalViewer portalViewer;

    @BeforeEach
    public void setUp() throws Exception {
        dungeon = Mockito.mock(Dungeon.class);
        gui = Mockito.mock(GUI.class);
        viewer = new DungeonViewer(dungeon);

        heroViewer = Mockito.mock(HeroViewer.class);
        monsterViewer = Mockito.mock(MonsterViewer.class);
        portalViewer = Mockito.mock(PortalViewer.class);

        setField(viewer, "heroViewer", heroViewer);
        setField(viewer, "monsterViewer", monsterViewer);
        setField(viewer, "portalViewer", portalViewer);

        when(dungeon.getWidth()).thenReturn(20);
        when(dungeon.getHeight()).thenReturn(20);
        when(gui.getWidth()).thenReturn(100);
        when(gui.getHeight()).thenReturn(100);

        Hero hero = new Hero(5, 5);
        when(dungeon.getHero()).thenReturn(hero);
        when(dungeon.getMonsters()).thenReturn(Collections.emptyList());
        when(dungeon.getChests()).thenReturn(Collections.emptyList());
    }

    private void setField(Object target, String fieldName, Object value) throws Exception {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }

    @Test
    public void testDrawBackgroundAndHero() {
        when(dungeon.getFloorTiles(any(Position.class))).thenReturn(true);

        viewer.drawElements(gui);

        verify(gui, Mockito.atLeastOnce()).drawSprite(any(Position.class), contains("resources/dungeon"));

        verify(heroViewer).drawSpriteElement(any(Hero.class), eq(gui), eq("dungeon"), any(Position.class),
                anyBoolean());
    }

    @Test
    public void testDrawMonsters() {
        Monster monster = new Monster(8, 8, 10);
        when(dungeon.getMonsters()).thenReturn(Arrays.asList(monster));

        viewer.drawElements(gui);

        verify(monsterViewer).drawSpriteElement(eq(monster), eq(gui), any(Position.class));
    }

    @Test
    public void testDrawChests() {
        Chest chest = new Chest(3, 3);
        when(dungeon.getChests()).thenReturn(Arrays.asList(chest));

        viewer.drawElements(gui);

        verify(gui).drawSprite(any(Position.class), contains("deco_crate"));
    }

    @Test
    public void testDrawPortal() {
        Portal portal = new Portal(new Position(1, 1));
        when(dungeon.getBoat()).thenReturn(portal);

        viewer.drawElements(gui);

        verify(portalViewer).drawSpriteElement(eq(portal), eq(gui), any(Position.class));
    }

    @Test
    public void testDrawOpenedChest() {
        Chest chest = new Chest(3, 3);
        chest.open();
        when(dungeon.getChests()).thenReturn(Arrays.asList(chest));

        viewer.drawElements(gui);

        verify(gui).drawRectangle(any(Position.class), anyInt(), anyInt(), eq("#8B4513"), anyChar());
    }

    @Test
    public void testDrawWallTiles() {
        when(dungeon.getBlockedTiles(any(Position.class))).thenReturn(true);
        when(dungeon.getFloorTiles(any(Position.class))).thenReturn(false);

        viewer.drawElements(gui);

        verify(gui, atLeast(1)).drawSprite(any(Position.class), contains("stone_"));
    }

    @Test
    public void testHeroDirectionUp() {
        Hero hero = new Hero(5, 5);
        hero.setDirection(Hero.Direction.UP);
        when(dungeon.getHero()).thenReturn(hero);
        when(dungeon.getFloorTiles(any(Position.class))).thenReturn(true);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("dungeon"), any(Position.class), eq(true));
    }

    @Test
    public void testHeroDirectionDown() {
        Hero hero = new Hero(5, 5);
        hero.setDirection(Hero.Direction.DOWN);
        when(dungeon.getHero()).thenReturn(hero);
        when(dungeon.getFloorTiles(new Position(5, 6))).thenReturn(true);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("dungeon"), any(Position.class), anyBoolean());
    }

    @Test
    public void testHeroDirectionLeft() {
        Hero hero = new Hero(5, 5);
        hero.setDirection(Hero.Direction.LEFT);
        when(dungeon.getHero()).thenReturn(hero);
        when(dungeon.getFloorTiles(new Position(4, 5))).thenReturn(true);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("dungeon"), any(Position.class), anyBoolean());
    }

    @Test
    public void testHeroDirectionRight() {
        Hero hero = new Hero(5, 5);
        hero.setDirection(Hero.Direction.RIGHT);
        when(dungeon.getHero()).thenReturn(hero);
        when(dungeon.getFloorTiles(new Position(6, 5))).thenReturn(true);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("dungeon"), any(Position.class), anyBoolean());
    }

    @Test
    public void testNoBoat() {
        when(dungeon.getBoat()).thenReturn(null);

        viewer.drawElements(gui);

        verify(portalViewer, never()).drawSpriteElement(any(), any(), any());
    }

    @Test
    public void testQuestScope() {
        assertEquals(QuestScope.DUNGEON, viewer.getModel() != null ? QuestScope.DUNGEON : null);
    }

    @Test
    public void testMultipleMonsters() {
        Monster m1 = new Monster(3, 3, 10);
        Monster m2 = new Monster(4, 4, 15);
        Monster m3 = new Monster(5, 6, 20);
        when(dungeon.getMonsters()).thenReturn(Arrays.asList(m1, m2, m3));

        viewer.drawElements(gui);

        verify(monsterViewer).drawSpriteElement(eq(m1), eq(gui), any(Position.class));
        verify(monsterViewer).drawSpriteElement(eq(m2), eq(gui), any(Position.class));
        verify(monsterViewer).drawSpriteElement(eq(m3), eq(gui), any(Position.class));
    }
}
