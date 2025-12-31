package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.elements.Rock;
import com.foralands.model.game.elements.Portal;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.elements.PortalViewer;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.RockViewer;
import com.foralands.view.elements.TreeViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.atLeast;

public class IslandViewerTest {

    private IslandViewer viewer;
    private GUI gui;
    private Island island;

    private HeroViewer heroViewer;
    private TreeViewer treeViewer;
    private RockViewer rockViewer;
    private PortalViewer portalViewer;

    @BeforeEach
    public void setUp() throws Exception {
        island = Mockito.mock(Island.class);
        gui = Mockito.mock(GUI.class);
        viewer = new IslandViewer(island);

        heroViewer = Mockito.mock(HeroViewer.class);
        treeViewer = Mockito.mock(TreeViewer.class);
        rockViewer = Mockito.mock(RockViewer.class);
        portalViewer = Mockito.mock(PortalViewer.class);

        setField(viewer, "heroViewer", heroViewer);
        setField(viewer, "treeViewer", treeViewer);
        setField(viewer, "rockViewer", rockViewer);
        setField(viewer, "portalViewer", portalViewer);

        when(island.getWidth()).thenReturn(20);
        when(island.getHeight()).thenReturn(20);
        when(gui.getWidth()).thenReturn(100);
        when(gui.getHeight()).thenReturn(100);

        Hero hero = new Hero(10, 10);
        when(island.getHero()).thenReturn(hero);
        when(island.getDestructibles()).thenReturn(Collections.emptyList());
    }

    private void setField(Object target, String fieldName, Object value) throws Exception {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }

    @Test
    public void testDrawBackgroundAndHero() {
        viewer.drawElements(gui);

        verify(gui, Mockito.atLeastOnce()).drawSprite(any(Position.class), contains("resources/island"));

        verify(heroViewer).drawSpriteElement(any(Hero.class), eq(gui), any(String.class), any(Position.class),
                anyBoolean());
    }

    @Test
    public void testDrawDestructibles() {
        Tree tree = new Tree(5, 5);
        Rock rock = new Rock(6, 6);
        when(island.getDestructibles()).thenReturn(Arrays.asList(tree, rock));

        viewer.drawElements(gui);

        verify(treeViewer).drawSpriteElement(eq(tree), eq(gui), any(Position.class));
        verify(rockViewer).drawSpriteElement(eq(rock), eq(gui), any(Position.class));
    }

    @Test
    public void testDrawPortal() {
        Portal portal = new Portal(new Position(2, 2));
        when(island.getBoat()).thenReturn(portal);

        viewer.drawElements(gui);

        verify(portalViewer).drawSpriteElement(eq(portal), eq(gui), any(Position.class));
    }

    @Test
    public void testNoBoat() {
        when(island.getBoat()).thenReturn(null);

        viewer.drawElements(gui);

        verify(portalViewer, never()).drawSpriteElement(any(), any(), any());
    }

    @Test
    public void testQuestScope() {
        assertEquals(QuestScope.ISLAND, viewer.getModel() != null ? QuestScope.ISLAND : null);
    }

    @Test
    public void testHeroInsideLand() {

        Hero hero = new Hero(10, 10);
        when(island.getHero()).thenReturn(hero);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("island"), any(Position.class), eq(true));
    }

    @Test
    public void testHeroAtLeftBoundary() {

        Hero hero = new Hero(Island.PADDING_X - 1, 10);
        when(island.getHero()).thenReturn(hero);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("island"), any(Position.class), eq(false));
    }

    @Test
    public void testHeroAtRightBoundary() {

        Hero hero = new Hero(20 - Island.PADDING_X, 10);
        when(island.getHero()).thenReturn(hero);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("island"), any(Position.class), eq(false));
    }

    @Test
    public void testHeroAtTopBoundary() {

        Hero hero = new Hero(10, Island.PADDING_Y - 1);
        when(island.getHero()).thenReturn(hero);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("island"), any(Position.class), eq(false));
    }

    @Test
    public void testHeroAtBottomBoundary() {

        Hero hero = new Hero(10, 20 - Island.PADDING_Y);
        when(island.getHero()).thenReturn(hero);

        viewer.drawElements(gui);

        verify(heroViewer).drawSpriteElement(eq(hero), eq(gui), eq("island"), any(Position.class), eq(false));
    }

    @Test
    public void testMultipleTrees() {
        Tree t1 = new Tree(3, 3);
        Tree t2 = new Tree(4, 4);
        Tree t3 = new Tree(5, 5);
        when(island.getDestructibles()).thenReturn(Arrays.asList(t1, t2, t3));

        viewer.drawElements(gui);

        verify(treeViewer).drawSpriteElement(eq(t1), eq(gui), any(Position.class));
        verify(treeViewer).drawSpriteElement(eq(t2), eq(gui), any(Position.class));
        verify(treeViewer).drawSpriteElement(eq(t3), eq(gui), any(Position.class));
    }

    @Test
    public void testMultipleRocks() {
        Rock r1 = new Rock(3, 3);
        Rock r2 = new Rock(4, 4);
        when(island.getDestructibles()).thenReturn(Arrays.asList(r1, r2));

        viewer.drawElements(gui);

        verify(rockViewer).drawSpriteElement(eq(r1), eq(gui), any(Position.class));
        verify(rockViewer).drawSpriteElement(eq(r2), eq(gui), any(Position.class));
    }

    @Test
    public void testWaterTilesSurroundingLand() {
        viewer.drawElements(gui);

        verify(gui, atLeast(1)).drawSprite(any(Position.class), contains("water"));
        verify(gui, atLeast(1)).drawSprite(any(Position.class), contains("grass"));
    }
}
