package com.foralands.model.menu;

import java.util.Arrays;

public class WinMenu extends Menu {
    private final long completionTimeMillis;

    public WinMenu(long completionTimeMillis) {
        super("MISSION COMPLETE", Arrays.asList(
                new Entry("Main Menu", Entry.Type.MAIN_MENU),
                new Entry("Exit", Entry.Type.EXIT)
        ));
        this.completionTimeMillis = completionTimeMillis;
    }

    public long getCompletionTimeMillis() {
        return completionTimeMillis;
    }
}