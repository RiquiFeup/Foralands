package com.foralands.model.menu;

import java.util.List;

public abstract class Menu {
    private final String title;
    private List<Entry> entries;
    private int currentEntry = 0;

    public Menu(String title, List<Entry> entries) {
        this.title = title;
        this.entries = entries;

    }

    public void nextEntry() {
        currentEntry++;
        if (currentEntry > entries.size() - 1)
            currentEntry = 0;
    }

    public void previousEntry() {
        currentEntry--;
        if (currentEntry < 0)
            currentEntry = entries.size() - 1;
    }

    public void setEntries(List<Entry> entries) {
        this.entries = entries;
        this.currentEntry = 0;
    }

    public Entry getEntry(int i) {
        return entries.get(i);
    }

    public Entry getCurrentEntry() {
        return entries.get(currentEntry);
    }

    public int getCurrentEntryIndex() {
        return currentEntry;
    }

    public boolean isSelected(int i) {
        return currentEntry == i;
    }

    public int getNumberEntries() {
        return this.entries.size();
    }

    public String getTitle() { return title;}
}