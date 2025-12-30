package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuestTest {
    @Test
    public void testQuestWithDefaultScope() {
        CollectionQuest quest = new CollectionQuest("Test", "Description", "Item", 5);
        assertEquals(QuestScope.ISLAND, quest.getScope());
    }

    @Test
    public void testQuestWithDungeonScope() {
        OpenChestsQuest quest = new OpenChestsQuest(2);
        assertEquals(QuestScope.DUNGEON, quest.getScope());
    }

    @Test
    public void testPrerequisiteSetAndGet() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Desc", "Item", 5);
        CollectionQuest quest = new CollectionQuest("Quest", "Desc", "Item", 5);

        assertFalse(quest.isLocked());

        quest.setPrerequisite(prereq);
        assertTrue(quest.isLocked());
    }

    @Test
    public void testCompleteWhileLocked() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Desc", "Item", 5);
        CollectionQuest quest = new CollectionQuest("Quest", "Desc", "Item", 5);
        quest.setPrerequisite(prereq);

        quest.complete();
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testCompleteAfterUnlocked() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Desc", "Item", 5);
        CollectionQuest quest = new CollectionQuest("Quest", "Desc", "Item", 5);
        quest.setPrerequisite(prereq);

        prereq.onEvent(new ItemCollectedEvent("Item", 5));
        assertTrue(prereq.isCompleted());
        assertFalse(quest.isLocked());

        quest.onEvent(new ItemCollectedEvent("Item", 5));
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testCannotCompleteAlreadyCompleted() {
        CollectionQuest quest = new CollectionQuest("Quest", "Desc", "Item", 5);
        quest.onEvent(new ItemCollectedEvent("Item", 5));
        assertTrue(quest.isCompleted());

        quest.complete();
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testGetName() {
        CollectionQuest quest = new CollectionQuest("MyQuest", "Desc", "Item", 5);
        assertEquals("MyQuest", quest.getName());
    }

    @Test
    public void testGetDescription() {
        CollectionQuest quest = new CollectionQuest("Quest", "MyDescription", "Item", 5);
        assertEquals("MyDescription", quest.getDescription());
    }

    @Test
    public void testIsCompletedInitiallyFalse() {
        CollectionQuest quest = new CollectionQuest("Quest", "Desc", "Item", 5);
        assertFalse(quest.isCompleted());
    }
}
