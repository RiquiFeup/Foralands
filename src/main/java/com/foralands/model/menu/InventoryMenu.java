package com.foralands.model.menu;

import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;

import java.util.ArrayList;
import java.util.List;

public class InventoryMenu extends Menu {

    private final Inventory inventory;

    public InventoryMenu(Inventory inventory) {
        super("INVENTORY", generateEntries(inventory));
        this.inventory = inventory;
    }

    private static List<Entry> generateEntries(Inventory inventory) {
        List<Entry> entries = new ArrayList<>();
        List<Item> items = inventory.getAllItems();

        if (items.isEmpty()) {

            entries.add(new Entry("Empty..."));
        } else {

            for (Item item : items) {

                entries.add(new Entry(item.toString()));
            }
        }
        return entries;
    }

    public Item getSelectedItem() {
        List<Item> items = inventory.getAllItems();

        if (items.isEmpty()) {
            return null;
        }

        int index = getCurrentEntryIndex();

        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }

        return null;
    }
}