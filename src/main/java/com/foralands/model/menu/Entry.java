package com.foralands.model.menu;

public class Entry {
    public enum Type { START_GAME, CREDITS,RESUME, MAIN_MENU, EXIT}

    private final String text;
    private final Type type;

    public Entry(String text, Type type) {
        this.text = text;
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public Type getType() {
        return type;
    }
}