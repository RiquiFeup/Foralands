package com.foralands.model.game.items;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<Item> items;
    private final int capacity;

    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    public void add(Item newItem) {
        if (newItem instanceof Resource) {
            Resource newRes = (Resource) newItem;
            for (Item item : items) {
                if (item instanceof Resource && item.getName().equals(newRes.getName())) {
                    ((Resource) item).addQuantity(newRes.getQuantity());
                    return;
                }
            }
        }

        if (items.size() < capacity) {
            items.add(newItem);
        }
    }

    public boolean hasItem(String name) {
        for (Item item : items) {
            if (item.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public Item getItem(String name) {
        for (Item item : items) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null;
    }

    public void removeItem(String name, int amount) {
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);

            if (item.getName().equals(name)) {

                if (item instanceof Resource) {
                    ((Resource) item).removeQuantity(amount);
                    if (((Resource) item).getQuantity() <= 0) {
                        items.remove(i);
                    }
                }
                else {
                    items.remove(i);
                }
                return;
            }
        }
    }


    public List<Item> getAllItems() {
        return items;
    }

    public boolean hasResources(List<Resource> recipe) {
        for (Resource req : recipe) {
            boolean found = false;
            for (Item i : items) {
                if (i instanceof Resource && i.getName().equals(req.getName())) {
                    if (((Resource) i).getQuantity() >= req.getQuantity()) {
                        found = true;
                    }
                    break;
                }
            }
            if (!found) return false;
        }
        return true;
    }

    public int ResourceQuantity(String resourceName) {
        for (Item i : items) {
            if (i instanceof Resource resource &&
                    resource.getName().equals(resourceName)) {
                return resource.getQuantity();
            }
        }
        return 0;
    }

    public void removeRecipeItems(List<Resource> recipe) {
        for (Resource req : recipe) {
            removeItem(req.getName(), req.getQuantity());
        }
    }
}