package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.DungeonClearedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DungeonClearQuestTest {

    private DungeonClearQuest quest;

    @BeforeEach
    public void setUp() {
        quest = new DungeonClearQuest();
    }

    @Test
    public void testQuestInitialization() {
        assertEquals("Limpeza Profunda", quest.getName());
        assertFalse(quest.isCompleted());
        assertEquals(QuestScope.DUNGEON, quest.getScope());
    }

    @Test
    public void testCompletesOnDungeonClearedEvent() {
        quest.onEvent(new DungeonClearedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testIgnoresOtherEvents() {
        quest.onEvent(new ItemCollectedEvent("TestItem", 5));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testDoesNotProcessWhenAlreadyCompleted() {
        quest.onEvent(new DungeonClearedEvent());
        assertTrue(quest.isCompleted());

        // Should not throw
        quest.onEvent(new DungeonClearedEvent());
        assertTrue(quest.isCompleted());
    }
}
