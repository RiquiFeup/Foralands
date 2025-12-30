package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.ChestOpenedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CollectorQuestTest {

    private CollectorQuest quest;

    @BeforeEach
    public void setUp() {
        quest = new CollectorQuest();
    }

    @Test
    public void testQuestInitialization() {
        assertEquals("Treasure Hunter", quest.getName());
        assertFalse(quest.isCompleted());
        assertEquals(QuestScope.DUNGEON, quest.getScope());
    }

    @Test
    public void testSetTargetCount() {
        quest.setTargetCount(3);

        // Open 2 chests - should not be complete
        quest.onEvent(new ChestOpenedEvent());
        quest.onEvent(new ChestOpenedEvent());
        assertFalse(quest.isCompleted());

        // Open 3rd chest - should be complete
        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testDefaultTargetCountIsOne() {
        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testIgnoresNonChestEvents() {
        quest.setTargetCount(1);
        quest.onEvent(new ItemCollectedEvent("TestItem", 5));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testSetTargetCountAtLeastOne() {
        quest.setTargetCount(0);

        // Should require at least 1 chest
        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testMultipleChestsProgress() {
        quest.setTargetCount(5);

        for (int i = 0; i < 4; i++) {
            quest.onEvent(new ChestOpenedEvent());
            assertFalse(quest.isCompleted());
        }

        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testDescriptionUpdates() {
        quest.setTargetCount(3);
        assertTrue(quest.getDescription().contains("3"));

        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.getDescription().contains("1/3"));
    }
}
