package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CollectionQuestTest {

    private CollectionQuest quest;

    @BeforeEach
    public void setUp() {
        quest = new CollectionQuest("Test Quest", "Collect 10 items", "TestItem", 10);
    }

    @Test
    public void testQuestInitialization() {
        assertEquals("Test Quest", quest.getName());
        assertEquals("Collect 10 items", quest.getDescription());
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testQuestNotCompletedWithInsufficientItems() {
        quest.onEvent(new ItemCollectedEvent("TestItem", 5));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testQuestCompletedWithExactItems() {
        quest.onEvent(new ItemCollectedEvent("TestItem", 10));
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testQuestCompletedWithExcessItems() {
        quest.onEvent(new ItemCollectedEvent("TestItem", 15));
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testQuestNotCompletedWithWrongItem() {
        quest.onEvent(new ItemCollectedEvent("WrongItem", 20));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testQuestIgnoresEventsAfterCompletion() {
        quest.onEvent(new ItemCollectedEvent("TestItem", 10));
        assertTrue(quest.isCompleted());

        // Should not throw or change state
        quest.onEvent(new ItemCollectedEvent("TestItem", 5));
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testQuestWithPrerequisiteIsLocked() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Prerequisite", "PrereqItem", 5);
        quest.setPrerequisite(prereq);

        assertTrue(quest.isLocked());

        // Should not process events while locked
        quest.onEvent(new ItemCollectedEvent("TestItem", 10));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testQuestUnlockedAfterPrerequisiteComplete() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Prerequisite", "PrereqItem", 5);
        quest.setPrerequisite(prereq);

        prereq.onEvent(new ItemCollectedEvent("PrereqItem", 5));
        assertTrue(prereq.isCompleted());
        assertFalse(quest.isLocked());

        quest.onEvent(new ItemCollectedEvent("TestItem", 10));
        assertTrue(quest.isCompleted());
    }
}
