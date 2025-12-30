package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.DungeonEnteredEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EnterDungeonQuestTest {

    private EnterDungeonQuest quest;

    @BeforeEach
    public void setUp() {
        quest = new EnterDungeonQuest();
    }

    @Test
    public void testQuestInitialization() {
        assertEquals("Explorador", quest.getName());
        assertFalse(quest.isCompleted());
        assertEquals(QuestScope.ISLAND, quest.getScope());
    }

    @Test
    public void testCompletesOnDungeonEnteredEvent() {
        quest.onEvent(new DungeonEnteredEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testIgnoresOtherEvents() {
        quest.onEvent(new ItemCollectedEvent("TestItem", 5));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testDoesNotProcessWhenAlreadyCompleted() {
        quest.onEvent(new DungeonEnteredEvent());
        assertTrue(quest.isCompleted());

        // Should not throw
        quest.onEvent(new DungeonEnteredEvent());
        assertTrue(quest.isCompleted());
    }
}
