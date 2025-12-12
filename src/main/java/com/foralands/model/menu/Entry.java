package com.foralands.model.menu;

public class Entry {
    public enum Type {
        START_GAME, CREDITS, RESUME, MAIN_MENU, EXIT, PLAY_AGAIN, NONE
    }

    private final String text;
    private final Type type;

    public Entry(String text, Type type) {
        this.text = text;
        this.type = type;
    }

    public Entry(String text) {
        this.text = text;
        this.type = Type.NONE;
    }

    public String getText() {
        return text;
    }

    public Type getType() {
        return type;
    }
}