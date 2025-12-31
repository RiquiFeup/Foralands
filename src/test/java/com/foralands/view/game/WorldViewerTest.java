package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.QuestScope;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class WorldViewerTest {

    private TestWorldViewer viewer;
    private GUI gui;
    private HeroEnvironment model;
    private Hero hero;
    private QuestManager questManager;

    static class TestWorldViewer extends WorldViewer<HeroEnvironment> {
        public boolean drawWorldCalled = false;
        public Position lastOffset;
        public int lastScreenW;
        public int lastScreenH;

        public TestWorldViewer(HeroEnvironment model) {
            super(model);
        }

        @Override
        protected void drawWorld(GUI gui, Position offset, int screenW, int screenH) {
            drawWorldCalled = true;
            lastOffset = offset;
            lastScreenW = screenW;
            lastScreenH = screenH;
        }

        @Override
        protected QuestScope getQuestScope() {
            return QuestScope.ISLAND;
        }
    }

    @BeforeEach
    public void setUp() {
        model = Mockito.mock(HeroEnvironment.class);
        gui = Mockito.mock(GUI.class);
        hero = Mockito.mock(Hero.class);
        questManager = Mockito.mock(QuestManager.class);

        when(model.getHero()).thenReturn(hero);
        when(model.getWidth()).thenReturn(20);
        when(model.getHeight()).thenReturn(15);
        when(model.areQuestsVisible()).thenReturn(true);
        when(hero.getQuestManager()).thenReturn(questManager);
        when(hero.getHealth()).thenReturn(100);

        when(gui.getWidth()).thenReturn(800);
        when(gui.getHeight()).thenReturn(600);

        viewer = new TestWorldViewer(model);
    }

    @Test
    public void testConstructor() {
        assertNotNull(viewer);
        assertEquals(model, viewer.getModel());
    }

    @Test
    public void testDrawElementsDrawsBackground() {
        viewer.drawElements(gui);

        verify(gui).drawRectangle(eq(new Position(0, 0)), eq(800), eq(600), eq("#202020"), eq(' '));
    }

    @Test
    public void testDrawElementsCallsDrawWorld() {
        viewer.drawElements(gui);

        assertTrue(viewer.drawWorldCalled);
    }

    @Test
    public void testDrawElementsDrawsHUD() {
        viewer.drawElements(gui);

        verify(gui).drawRectangle(any(Position.class), eq(800), eq(40), eq("#000000"), eq(' '));
    }

    @Test
    public void testDrawElementsDrawsQuestsWhenVisible() {
        when(model.areQuestsVisible()).thenReturn(true);

        viewer.drawElements(gui);

        verify(hero, atLeastOnce()).getQuestManager();
    }

    @Test
    public void testDrawElementsSkipsQuestsWhenNotVisible() {
        when(model.areQuestsVisible()).thenReturn(false);

        viewer.drawElements(gui);

        verify(model).areQuestsVisible();
    }

    @Test
    public void testDrawWorldReceivesCorrectOffset() {
        viewer.drawElements(gui);

        assertEquals(320, viewer.lastOffset.getX());
        assertEquals(220, viewer.lastOffset.getY());
    }

    @Test
    public void testDrawWorldReceivesCorrectScreenDimensions() {
        viewer.drawElements(gui);

        assertEquals(800, viewer.lastScreenW);
        assertEquals(560, viewer.lastScreenH);
    }

    @Test
    public void testDrawWorldWithLargeMapWidthCentersAtZero() {

        when(model.getWidth()).thenReturn(200);

        viewer.drawElements(gui);

        assertEquals(0, viewer.lastOffset.getX());
    }

    @Test
    public void testDrawWorldWithLargeMapHeightCentersAtZero() {

        when(model.getHeight()).thenReturn(100);

        viewer.drawElements(gui);

        assertEquals(0, viewer.lastOffset.getY());
    }

    @Test
    public void testDifferentScreenSizes() {
        when(gui.getWidth()).thenReturn(1024);
        when(gui.getHeight()).thenReturn(768);

        viewer.drawElements(gui);

        assertEquals(1024, viewer.lastScreenW);
        assertEquals(728, viewer.lastScreenH);
    }

    @Test
    public void testSpriteSize() {

        assertEquals(8, TestWorldViewer.SPRITE_SIZE);
    }

    @Test
    public void testQuestScope() {
        assertEquals(QuestScope.ISLAND, viewer.getQuestScope());
    }
}
