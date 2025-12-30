package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.ChestOpenedEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OpenChestsQuestTest {

    private OpenChestsQuest quest;

    @BeforeEach
    public void setUp() {
        quest = new OpenChestsQuest(2);
    }

    @Test
    public void testQuestInitialization() {
        assertEquals("Treasure Hunter", quest.getName());
        assertEquals("Open 2 chests.", quest.getDescription());
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testSingleChestDescription() {
        OpenChestsQuest singleQuest = new OpenChestsQuest(1);
        assertEquals("Open 1 chest.", singleQuest.getDescription());
    }

    @Test
    public void testQuestNotCompletedWithOneChest() {
        quest.onEvent(new ChestOpenedEvent());
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testQuestCompletedWithTwoChests() {
        quest.onEvent(new ChestOpenedEvent());
        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testQuestCompletedWithExcessChests() {
        quest.onEvent(new ChestOpenedEvent());
        quest.onEvent(new ChestOpenedEvent());
        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testQuestIgnoresWrongEventType() {
        quest.onEvent(new ItemCollectedEvent("Wood", 10));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testQuestIgnoresEventsAfterCompletion() {
        quest.onEvent(new ChestOpenedEvent());
        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());

        quest.onEvent(new ChestOpenedEvent());
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testQuestScope() {
        assertEquals(QuestScope.DUNGEON, quest.getScope());
    }
}
