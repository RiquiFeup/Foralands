package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.menu.ShopMenu;
import com.foralands.model.menu.ShopItem;
import com.foralands.view.Viewer;

public class ShopViewer extends Viewer<ShopMenu> {

    public ShopViewer(ShopMenu menu) {
        super(menu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawRectangle(new Position(0, 0), gui.getWidth(), gui.getHeight(), "#000000", ' ');

        int startX = 20;
        int currentY = 20;
        int lineHeight = 18;

        gui.drawBigText(new Position(startX, currentY), "=== CRAFTING SHOP ===", "#00FF00");
        currentY += 30;

        String resourcesText = getPlayerResourcesString();
        gui.drawText(new Position(startX, currentY), resourcesText, "#FFD700", "#000000");
        currentY += 20;

        gui.drawText(new Position(startX, currentY), "Items Available:", "#FFFFFF", "#000000");
        currentY += 20;

        for (int i = 0; i < getModel().getNumberEntries(); i++) {
            boolean isSelected = (i == getModel().getCurrentEntryIndex());
            ShopItem item = getModel().getShopItems().get(i);
            boolean canAfford = getModel().canAfford(item);
            String text = getModel().getEntry(i).getText();

            String color = canAfford ? "#FFFFFF" : "#AAAAAA";

            if (isSelected) {
                text = "> " + text;
                color = "#FFFF00";
            } else {
                text = "  " + text;
            }

            gui.drawText(new Position(startX + 10, currentY), text, color, "#000000");
            currentY += lineHeight;
        }

        gui.drawText(new Position(startX, gui.getHeight() - 30), "[ESC] Back   [ENTER] Craft", "#666666", "#000000");
    }

    private String getPlayerResourcesString() {
        StringBuilder sb = new StringBuilder("Resources: ");
        boolean foundAny = false;
        for (Item item : getModel().getPlayerInventory().getAllItems()) {
            if (item instanceof Resource r) {
                sb.append(r.getName()).append(": ").append(r.getQuantity()).append("  ");
                foundAny = true;
            }
        }
        return foundAny ? sb.toString() : "Resources: None";
    }
}