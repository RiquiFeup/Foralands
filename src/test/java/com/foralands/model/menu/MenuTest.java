package com.foralands.model.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MenuTest {

    private TestMenu menu;
    private List<Entry> entries;

    // Concrete implementation for testing
    private static class TestMenu extends Menu {
        public TestMenu(String title, List<Entry> entries) {
            super(title, entries);
        }
    }

    @BeforeEach
    public void setUp() {
        entries = new ArrayList<>();
        entries.add(new Entry("Entry 1", Entry.Type.START_GAME));
        entries.add(new Entry("Entry 2", Entry.Type.RULES));
        entries.add(new Entry("Entry 3", Entry.Type.EXIT));
        menu = new TestMenu("Test Menu", entries);
    }

    @Test
    public void testGetTitle() {
        assertEquals("Test Menu", menu.getTitle());
    }

    @Test
    public void testGetNumberEntries() {
        assertEquals(3, menu.getNumberEntries());
    }

    @Test
    public void testInitialCurrentEntryIsFirst() {
        assertEquals(0, menu.getCurrentEntryIndex());
        assertEquals(entries.get(0), menu.getCurrentEntry());
    }

    @Test
    public void testNextEntry() {
        menu.nextEntry();
        assertEquals(1, menu.getCurrentEntryIndex());

        menu.nextEntry();
        assertEquals(2, menu.getCurrentEntryIndex());
    }

    @Test
    public void testNextEntryWrapsAround() {
        menu.nextEntry();
        menu.nextEntry();
        menu.nextEntry(); // Should wrap to 0

        assertEquals(0, menu.getCurrentEntryIndex());
    }

    @Test
    public void testPreviousEntry() {
        menu.nextEntry();
        menu.nextEntry();
        assertEquals(2, menu.getCurrentEntryIndex());

        menu.previousEntry();
        assertEquals(1, menu.getCurrentEntryIndex());
    }

    @Test
    public void testPreviousEntryWrapsAround() {
        assertEquals(0, menu.getCurrentEntryIndex());
        menu.previousEntry(); // Should wrap to last

        assertEquals(2, menu.getCurrentEntryIndex());
    }

    @Test
    public void testIsSelected() {
        assertTrue(menu.isSelected(0));
        assertFalse(menu.isSelected(1));
        assertFalse(menu.isSelected(2));

        menu.nextEntry();
        assertFalse(menu.isSelected(0));
        assertTrue(menu.isSelected(1));
    }

    @Test
    public void testGetEntry() {
        assertEquals(entries.get(0), menu.getEntry(0));
        assertEquals(entries.get(1), menu.getEntry(1));
        assertEquals(entries.get(2), menu.getEntry(2));
    }

    @Test
    public void testSetEntriesResetsCurrent() {
        menu.nextEntry();
        menu.nextEntry();
        assertEquals(2, menu.getCurrentEntryIndex());

        List<Entry> newEntries = new ArrayList<>();
        newEntries.add(new Entry("New Entry 1"));
        newEntries.add(new Entry("New Entry 2"));
        menu.setEntries(newEntries);

        assertEquals(0, menu.getCurrentEntryIndex());
        assertEquals(2, menu.getNumberEntries());
    }
}
