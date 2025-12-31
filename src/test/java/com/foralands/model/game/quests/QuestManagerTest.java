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

        Quest lumberjack = questManager.getQuests().get(0);
        assertFalse(lumberjack.isCompleted());

        questManager.notify(new ItemCollectedEvent("Wood", 15));

        assertTrue(lumberjack.isCompleted());
    }

    @Test
    public void testNotifyDoesNotCompleteLockedQuest() {
        Quest buyer = questManager.getQuests().get(1);
        assertTrue(buyer.isLocked());

        questManager.notify(new ItemCollectedEvent("Wooden Axe", 1));

        assertFalse(buyer.isCompleted());
    }

    @Test
    public void testQuestChainProgression() {
        Quest lumberjack = questManager.getQuests().get(0);
        Quest buyer = questManager.getQuests().get(1);

        questManager.notify(new ItemCollectedEvent("Wood", 15));
        assertTrue(lumberjack.isCompleted());

        assertFalse(buyer.isLocked());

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

        assertTrue(questManager.getQuests().size() > 5);
    }
}
