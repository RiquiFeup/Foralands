package com.foralands.model.menu;

import java.util.Arrays;

public class DeathMenu extends Menu {
    public DeathMenu() {
        super("YOU DIED", Arrays.asList(
                new Entry("Play Again", Entry.Type.PLAY_AGAIN),
                new Entry("Main Menu", Entry.Type.MAIN_MENU),
                new Entry("Exit", Entry.Type.EXIT)));
    }
}
