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
                    System.out.println("🎒 [Stack] Atualizado: " + item.toString());
                    return;
                }
            }
        }


        if (items.size() < capacity) {
            items.add(newItem);
            System.out.println("🎒 [Novo] Adicionado: " + newItem.getName());
        } else {
            System.out.println("⚠️ Inventário Cheio! O item " + newItem.getName() + " perdeu-se.");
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

    public void removeRecipeItems(List<Resource> recipe) {

        for (Resource req : recipe) {
            for (Item i : items) {
                if (i instanceof Resource && i.getName().equals(req.getName())) {
                    ((Resource) i).removeQuantity(req.getQuantity());

                    if (((Resource) i).getQuantity() <= 0) {
                        items.remove(i);
                    }
                    break;
                }
            }
        }
    }
}