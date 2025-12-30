package com.foralands.view.menu;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.ShopItem;
import com.foralands.model.menu.ShopMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class ShopViewerTest {

    private ShopMenu menu;
    private ShopViewer viewer;
    private GUI gui;

    @BeforeEach
    public void setUp() {
        menu = mock(ShopMenu.class);
        viewer = new ShopViewer(menu);
        gui = mock(GUI.class);
        when(gui.getWidth()).thenReturn(800);
        when(gui.getHeight()).thenReturn(600);
    }

    @Test
    public void testDrawElements() {

        Inventory playerInventory = mock(Inventory.class);
        Resource wood = mock(Resource.class);
        when(wood.getName()).thenReturn("Wood");
        when(wood.getQuantity()).thenReturn(10);
        when(playerInventory.getAllItems()).thenReturn(List.of(wood));
        when(menu.getPlayerInventory()).thenReturn(playerInventory);

        ShopItem shopItem = mock(ShopItem.class);
        when(menu.getNumberEntries()).thenReturn(1);
        when(menu.getShopItems()).thenReturn(List.of(shopItem));
        when(menu.getEntry(0)).thenReturn(new Entry("Sword"));
        when(menu.getCurrentEntryIndex()).thenReturn(0);
        when(menu.canAfford(shopItem)).thenReturn(true);

        viewer.drawElements(gui);

        verify(gui).drawRectangle(eq(new Position(0, 0)), eq(800), eq(600), eq("#000000"), anyChar());

        verify(gui).drawBigText(eq(new Position(20, 20)), eq("=== CRAFTING SHOP ==="), eq("#00FF00"));

        verify(gui).drawText(eq(new Position(20, 50)), contains("Wood: 10"), eq("#FFD700"), eq("#000000"));

        verify(gui).drawText(eq(new Position(20, 70)), eq("Items Available:"), eq("#FFFFFF"), eq("#000000"));

        verify(gui).drawText(eq(new Position(30, 90)), eq("> Sword"), eq("#FFFF00"), eq("#000000"));

        verify(gui).drawText(eq(new Position(20, 570)), anyString(), eq("#666666"), eq("#000000"));
    }
}
