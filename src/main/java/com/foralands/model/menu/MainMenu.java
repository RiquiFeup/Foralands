package com.foralands.model.menu;

import java.util.Arrays;

public class MainMenu extends Menu {
    public MainMenu() {
        super("FORALANDS", Arrays.asList(
                new Entry("Start Game", Entry.Type.START_GAME),
                new Entry("Rules & Credits", Entry.Type.CREDITS),
                new Entry("Exit", Entry.Type.EXIT)
        ));
    }
}