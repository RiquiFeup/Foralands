package com.foralands.model.menu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EntryTest {

    @Test
    public void testEntryWithType() {
        Entry entry = new Entry("Start Game", Entry.Type.START_GAME);

        assertEquals("Start Game", entry.getText());
        assertEquals(Entry.Type.START_GAME, entry.getType());
    }

    @Test
    public void testEntryWithoutType() {
        Entry entry = new Entry("Some Entry");

        assertEquals("Some Entry", entry.getText());
        assertEquals(Entry.Type.NONE, entry.getType());
    }

    @Test
    public void testAllEntryTypes() {
        assertEquals(Entry.Type.START_GAME, new Entry("Test", Entry.Type.START_GAME).getType());
        assertEquals(Entry.Type.RULES, new Entry("Test", Entry.Type.RULES).getType());
        assertEquals(Entry.Type.RESUME, new Entry("Test", Entry.Type.RESUME).getType());
        assertEquals(Entry.Type.MAIN_MENU, new Entry("Test", Entry.Type.MAIN_MENU).getType());
        assertEquals(Entry.Type.EXIT, new Entry("Test", Entry.Type.EXIT).getType());
        assertEquals(Entry.Type.PLAY_AGAIN, new Entry("Test", Entry.Type.PLAY_AGAIN).getType());
        assertEquals(Entry.Type.NONE, new Entry("Test", Entry.Type.NONE).getType());
    }

    @Test
    public void testGetText() {
        Entry entry = new Entry("My Text", Entry.Type.NONE);
        assertEquals("My Text", entry.getText());
    }
}
