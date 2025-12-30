package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.DungeonClearedEvent;
import com.foralands.model.game.quests.events.GameEvent;
import com.foralands.model.game.quests.events.ItemCollectedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QuestManagerTest {

    private QuestManager questManager;

    @BeforeEach
    public void setUp() {
        questManager = new QuestManager();
    }

    @Test
    public void testQuestManagerInitializesQuests() {
        assertNotNull(questManager.getQuests());
        assertFalse(questManager.getQuests().isEmpty());
    }

    @Test
    public void testIsQuestCompletedReturnsFalseForIncomplete() {
        assertFalse(questManager.isQuestCompleted("Lumberjack"));
    }

    @Test
    public void testIsQuestCompletedReturnsFalseForNonExistent() {
        assertFalse(questManager.isQuestCompleted("NonExistentQuest"));
    }

    @Test
    public void testNotifyPropagatesEventToQuests() {
        // Get the first quest (Lumberjack - needs 15 wood)
        Quest lumberjack = questManager.getQuests().get(0);
        assertFalse(lumberjack.isCompleted());

        // Notify with enough items to complete
        questManager.notify(new ItemCollectedEvent("Wood", 15));

        assertTrue(lumberjack.isCompleted());
    }

    @Test
    public void testNotifyDoesNotCompleteLockedQuest() {
        // The second quest (Buyer) has a prerequisite (Lumberjack)
        Quest buyer = questManager.getQuests().get(1);
        assertTrue(buyer.isLocked());

        // Try to complete Buyer without completing Lumberjack
        questManager.notify(new ItemCollectedEvent("Wooden Axe", 1));

        assertFalse(buyer.isCompleted());
    }

    @Test
    public void testQuestChainProgression() {
        Quest lumberjack = questManager.getQuests().get(0);
        Quest buyer = questManager.getQuests().get(1);

        // Complete Lumberjack first
        questManager.notify(new ItemCollectedEvent("Wood", 15));
        assertTrue(lumberjack.isCompleted());

        // Now Buyer should be unlocked
        assertFalse(buyer.isLocked());

        // Complete Buyer
        questManager.notify(new ItemCollectedEvent("Wooden Axe", 1));
        assertTrue(buyer.isCompleted());
    }

    @Test
    public void testIsQuestCompletedReturnsTrueAfterCompletion() {
        questManager.notify(new ItemCollectedEvent("Wood", 15));
        assertTrue(questManager.isQuestCompleted("Lumberjack"));
    }

    @Test
    public void testGetQuestsReturnsAllQuests() {
        // QuestManager initializes with multiple quests
        assertTrue(questManager.getQuests().size() > 5);
    }
}
