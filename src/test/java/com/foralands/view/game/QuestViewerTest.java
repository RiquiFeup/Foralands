package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.game.quests.Quest;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.game.quests.QuestScope;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class QuestViewerTest {

    private QuestViewer viewer;
    private GUI gui;
    private QuestManager questManager;

    @BeforeEach
    public void setUp() {
        viewer = new QuestViewer();
        gui = Mockito.mock(GUI.class);
        questManager = Mockito.mock(QuestManager.class);
    }

    @Test
    public void testDrawIslandScope() {
        Quest completedQuest = createQuest("Completed", "Desc 1", true, false, QuestScope.ISLAND);
        Quest activeQuest = createQuest("Active", "Desc 2", false, false, QuestScope.ISLAND);
        Quest lockedQuest = createQuest("Locked", "Desc 3", false, true, QuestScope.ISLAND);
        Quest dungeonQuest = createQuest("Dungeon", "Desc 4", false, false, QuestScope.DUNGEON);

        when(questManager.getQuests())
                .thenReturn(Arrays.asList(completedQuest, activeQuest, lockedQuest, dungeonQuest));

        viewer.draw(gui, questManager, 800, QuestScope.ISLAND);

        verify(gui).drawRightAligned(eq(20), eq("=== QUESTS ==="), eq("#FFFF00"));

        verify(gui).drawRightAligned(eq(45), eq("[V] Completed"), eq("#00FF00"));

        verify(gui).drawRightAligned(eq(45 + 18), eq("[ ] Active"), eq("#FFFFFF"));
        verify(gui).drawRightAligned(eq(45 + 18 + 18), eq("Desc 2"), eq("#AAAAAA"));

        verify(gui, never()).drawRightAligned(anyInt(), eq("[ ] Locked"), anyString());

        verify(gui, never()).drawRightAligned(anyInt(), eq("[ ] Dungeon"), anyString());
    }

    @Test
    public void testDrawDungeonScope() {
        Quest dungeonQuest = createQuest("Dungeon Q", "Kill Monster", false, false, QuestScope.DUNGEON);
        Quest islandQuest = createQuest("Island Q", "Cut Tree", false, false, QuestScope.ISLAND);

        when(questManager.getQuests()).thenReturn(Arrays.asList(dungeonQuest, islandQuest));

        viewer.draw(gui, questManager, 800, QuestScope.DUNGEON);

        verify(gui).drawRightAligned(eq(20), eq("=== DUNGEON ==="), eq("#FFFF00"));

        verify(gui).drawRightAligned(eq(45), eq("[ ] Dungeon Q"), eq("#FFFFFF"));

        verify(gui, never()).drawRightAligned(anyInt(), eq("[ ] Island Q"), anyString());
    }

    private Quest createQuest(String name, String desc, boolean completed, boolean locked, QuestScope scope) {
        Quest q = Mockito.mock(Quest.class);
        when(q.getName()).thenReturn(name);
        when(q.getDescription()).thenReturn(desc);
        when(q.isCompleted()).thenReturn(completed);
        when(q.isLocked()).thenReturn(locked);
        when(q.getScope()).thenReturn(scope);
        return q;
    }
}
