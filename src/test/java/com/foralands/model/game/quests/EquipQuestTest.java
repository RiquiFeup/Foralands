package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.ItemCollectedEvent;
import com.foralands.model.game.quests.events.ItemEquippedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EquipQuestTest {

    private EquipQuest quest;

    @BeforeEach
    public void setUp() {
        quest = new EquipQuest("Test Equip Quest", "Equip the sword", "Wooden Sword");
    }

    @Test
    public void testQuestInitialization() {
        assertEquals("Test Equip Quest", quest.getName());
        assertEquals("Equip the sword", quest.getDescription());
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testCompletesOnCorrectItemEquipped() {
        quest.onEvent(new ItemEquippedEvent("Wooden Sword"));
        assertTrue(quest.isCompleted());
    }

    @Test
    public void testDoesNotCompleteOnWrongItemEquipped() {
        quest.onEvent(new ItemEquippedEvent("Stone Sword"));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testIgnoresNonEquipEvents() {
        quest.onEvent(new ItemCollectedEvent("Wooden Sword", 1));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testDoesNotProcessWhenLocked() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Get items", "Item", 5);
        quest.setPrerequisite(prereq);

        assertTrue(quest.isLocked());
        quest.onEvent(new ItemEquippedEvent("Wooden Sword"));
        assertFalse(quest.isCompleted());
    }

    @Test
    public void testCompletesAfterPrerequisiteUnlocked() {
        CollectionQuest prereq = new CollectionQuest("Prereq", "Get items", "Item", 5);
        quest.setPrerequisite(prereq);

        prereq.onEvent(new ItemCollectedEvent("Item", 5));
        assertTrue(prereq.isCompleted());
        assertFalse(quest.isLocked());

        quest.onEvent(new ItemEquippedEvent("Wooden Sword"));
        assertTrue(quest.isCompleted());
    }
}
