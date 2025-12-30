package com.foralands.model.menu;

import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.Sword;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InventoryMenuTest {

    private InventoryMenu menu;
    private Inventory inventory;

    @BeforeEach
    public void setUp() {
        inventory = Mockito.mock(Inventory.class);
    }

    @Test
    public void testEmptyInventoryShowsEmptyMessage() {
        when(inventory.getAllItems()).thenReturn(new ArrayList<>());

        menu = new InventoryMenu(inventory);

        assertEquals(1, menu.getNumberEntries());
        assertEquals("Empty...", menu.getEntry(0).getText());
    }

    @Test
    public void testInventoryWithItemsShowsItems() {
        List items = new ArrayList<>();
        Sword sword = new Sword("Test Sword", 5);
        Resource wood = new Resource("Wood", 10);
        items.add(sword);
        items.add(wood);

        when(inventory.getAllItems()).thenReturn(items);

        menu = new InventoryMenu(inventory);

        assertEquals(2, menu.getNumberEntries());
    }

    @Test
    public void testGetSelectedItemReturnsCorrectItem() {
        List items = new ArrayList<>();
        Sword sword = new Sword("Test Sword", 5);
        items.add(sword);

        when(inventory.getAllItems()).thenReturn(items);

        menu = new InventoryMenu(inventory);

        assertEquals(sword, menu.getSelectedItem());
    }

    @Test
    public void testGetSelectedItemReturnsNullOnEmptyInventory() {
        when(inventory.getAllItems()).thenReturn(new ArrayList<>());

        menu = new InventoryMenu(inventory);

        assertNull(menu.getSelectedItem());
    }

    @Test
    public void testNavigationChangesSelectedItem() {
        List items = new ArrayList<>();
        Sword sword1 = new Sword("Sword 1", 5);
        Sword sword2 = new Sword("Sword 2", 10);
        items.add(sword1);
        items.add(sword2);

        when(inventory.getAllItems()).thenReturn(items);

        menu = new InventoryMenu(inventory);

        assertEquals(sword1, menu.getSelectedItem());
        menu.nextEntry();
        assertEquals(sword2, menu.getSelectedItem());
    }

    @Test
    public void testMenuTitleIsInventory() {
        when(inventory.getAllItems()).thenReturn(new ArrayList<>());

        menu = new InventoryMenu(inventory);

        assertEquals("INVENTORY", menu.getTitle());
    }
}
