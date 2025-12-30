package com.foralands.model.menu;

import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.Sword;
import com.foralands.model.game.quests.QuestManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ShopMenuTest {

    private Inventory inventory;
    private QuestManager questManager;

    @BeforeEach
    public void setUp() {
        inventory = Mockito.mock(Inventory.class);
        questManager = Mockito.mock(QuestManager.class);
    }

    @Test
    public void testEmptyShopWhenNoQuestsCompleted() {
        when(questManager.isQuestCompleted(anyString())).thenReturn(false);

        ShopMenu menu = new ShopMenu(inventory, questManager);

        assertEquals(0, menu.getShopItems().size());
    }

    @Test
    public void testAxeAvailableAfterLumberjackQuest() {
        when(questManager.isQuestCompleted("Lumberjack")).thenReturn(true);
        when(questManager.isQuestCompleted(anyString())).thenReturn(false);
        when(questManager.isQuestCompleted("Lumberjack")).thenReturn(true);

        ShopMenu menu = new ShopMenu(inventory, questManager);

        assertEquals(1, menu.getShopItems().size());
        assertTrue(menu.getShopItems().get(0).getName().contains("Axe"));
    }

    @Test
    public void testGetSelectedItem() {
        when(questManager.isQuestCompleted("Lumberjack")).thenReturn(true);

        ShopMenu menu = new ShopMenu(inventory, questManager);

        assertNotNull(menu.getSelectedItem());
    }

    @Test
    public void testGetSelectedItemReturnsNullWhenEmpty() {
        when(questManager.isQuestCompleted(anyString())).thenReturn(false);

        ShopMenu menu = new ShopMenu(inventory, questManager);

        assertNull(menu.getSelectedItem());
    }

    @Test
    public void testCanAffordDelegatesToInventory() {
        when(questManager.isQuestCompleted("Lumberjack")).thenReturn(true);
        when(inventory.hasResources(anyList())).thenReturn(true);

        ShopMenu menu = new ShopMenu(inventory, questManager);
        ShopItem item = menu.getSelectedItem();

        assertTrue(menu.canAfford(item));
        verify(inventory, times(1)).hasResources(anyList());
    }

    @Test
    public void testBuyItemWhenAffordable() {
        when(questManager.isQuestCompleted("Lumberjack")).thenReturn(true);
        when(inventory.hasResources(anyList())).thenReturn(true);

        ShopMenu menu = new ShopMenu(inventory, questManager);
        ShopItem item = menu.getSelectedItem();

        Item bought = menu.buyItem(item);

        assertNotNull(bought);
        verify(inventory, times(1)).removeRecipeItems(anyList());
        verify(inventory, times(1)).add(any());
    }

    @Test
    public void testBuyItemReturnsNullWhenNotAffordable() {
        when(questManager.isQuestCompleted("Lumberjack")).thenReturn(true);
        when(inventory.hasResources(anyList())).thenReturn(false);

        ShopMenu menu = new ShopMenu(inventory, questManager);
        ShopItem item = menu.getSelectedItem();

        Item bought = menu.buyItem(item);

        assertNull(bought);
        verify(inventory, never()).removeRecipeItems(anyList());
    }

    @Test
    public void testGetPlayerInventory() {
        ShopMenu menu = new ShopMenu(inventory, questManager);
        assertEquals(inventory, menu.getPlayerInventory());
    }

    @Test
    public void testGetQuestManager() {
        ShopMenu menu = new ShopMenu(inventory, questManager);
        assertEquals(questManager, menu.getQuestManager());
    }

    @Test
    public void testMenuTitleIsShop() {
        ShopMenu menu = new ShopMenu(inventory, questManager);
        assertEquals("SHOP", menu.getTitle());
    }
}
