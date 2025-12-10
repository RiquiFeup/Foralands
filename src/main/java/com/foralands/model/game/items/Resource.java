package com.foralands.model.game.items;

public class Resource extends Item {
    private int quantity;

    public Resource(String name, int quantity) {
        super(name);
        this.quantity = quantity;
    }

    public int getQuantity() { return quantity; }
    public void addQuantity(int amount) { this.quantity += amount; }
    public void removeQuantity(int amount) { this.quantity -= amount; }

    @Override
    public String toString() { return getName() + " x" + quantity; }
}