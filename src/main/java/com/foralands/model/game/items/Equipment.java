package com.foralands.model.game.items;

public abstract class Equipment extends Item {
    private final int price;

    public Equipment(String name, int price) {
        super(name);
        this.price = price;
    }

    public int getPrice() { return price; }
}