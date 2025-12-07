package com.foralands.model.menu;

import java.util.Arrays;

public class PauseMenu extends Menu {
    public PauseMenu() {
        super("PAUSED", Arrays.asList(
                new Entry("Resume Game", Entry.Type.RESUME),
                new Entry("Main Menu", Entry.Type.MAIN_MENU)
        ));
    }
}