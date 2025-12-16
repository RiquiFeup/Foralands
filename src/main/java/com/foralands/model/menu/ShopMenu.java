package com.foralands.model.menu;

import com.foralands.model.game.items.*;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.menu.factory.ShopFactory;

import java.util.ArrayList;
import java.util.List;

public class ShopMenu extends Menu {

    private final Inventory playerInventory;
    private final QuestManager questManager;
    private final List<ShopItem> shopItems;

    public ShopMenu(Inventory playerInventory, QuestManager questManager) {
        super("SHOP", new ArrayList<>());

        this.playerInventory = playerInventory;
        this.questManager = questManager;

        this.shopItems = createShopItems();

        setEntries(generateEntries());
    }

    private List<Entry> generateEntries() {
        List<Entry> entries = new ArrayList<>();

        for (ShopItem item : this.shopItems) {
            StringBuilder priceStr = new StringBuilder(" [");
            List<Resource> priceList = item.getPrice();

            for (int i = 0; i < priceList.size(); i++) {
                Resource r = priceList.get(i);
                priceStr.append(r.getQuantity()).append(" ").append(r.getName());
                if (i < priceList.size() - 1) priceStr.append(", ");
            }
            priceStr.append("]");

            entries.add(new Entry(item.getName() + priceStr));
        }
        return entries;
    }


    private List<ShopItem> createShopItems() {
        List<ShopItem> items = new ArrayList<>();

        if (questManager.isQuestCompleted("Lumberjack")) {
            items.add(ShopFactory.create(
                    "Axe",
                    new Axe("Wooden Axe", 1),
                    new Resource("Wood", 15)
            ));
        }
        if (questManager.isQuestCompleted("Preparation")) {
            items.add(ShopFactory.create(
                    "Sword",
                    new Sword("Wooden Sword", 1),
                    new Resource("Wood", 10)
            ));
        }
        if (questManager.isQuestCompleted("The Miner")) {
            items.add(ShopFactory.create(
                    "Pickaxe",
                    new Pickaxe("Stone Pickaxe", 2),
                    new Resource("Stone", 15)
            ));
        }
        if (questManager.isQuestCompleted("Upgrade")) {
            items.add(ShopFactory.create(
                    "Sword",
                    new Sword("Stone Sword", 3),
                    new Resource("Stone", 10)
            ));
        }

        return items;
    }

    public ShopItem getSelectedItem() {
        int index = getCurrentEntryIndex();
        if (index >= 0 && index < shopItems.size()) {
            return shopItems.get(index);
        }
        return null;
    }

    public Inventory getPlayerInventory() {
        return playerInventory;
    }

    public QuestManager getQuestManager() {
        return questManager;
    }

    public List<ShopItem> getShopItems() {
        return shopItems;
    }

    public boolean canAfford(ShopItem item) {
        return playerInventory.hasResources(item.getPrice());
    }

    public Item buyItem(ShopItem item) {
        if (canAfford(item)) {
            playerInventory.removeRecipeItems(item.getPrice());
            Item created = item.getItem();
            playerInventory.add(created);

            return created;
        }
        return null;
    }
}