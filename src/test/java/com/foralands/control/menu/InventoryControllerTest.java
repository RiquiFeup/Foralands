package com.foralands.control.menu;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.items.Equipment;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Resource;
import com.foralands.model.game.items.Sword;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.model.menu.Entry;
import com.foralands.model.menu.InventoryMenu;
import com.foralands.states.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class InventoryControllerTest {

    private InventoryController controller;
    private InventoryMenu menu;
    private State<?> previousState;
    private Game game;
    private Hero hero;
    private QuestManager questManager;
    private HeroEnvironment heroEnvironment;

    @BeforeEach
    public void setUp() {
        menu = Mockito.mock(InventoryMenu.class);
        previousState = Mockito.mock(State.class);
        game = Mockito.mock(Game.class);
        hero = Mockito.mock(Hero.class);
        questManager = Mockito.mock(QuestManager.class);
        heroEnvironment = Mockito.mock(HeroEnvironment.class);

        when(heroEnvironment.getHero()).thenReturn(hero);
        when(hero.getQuestManager()).thenReturn(questManager);
        doReturn(heroEnvironment).when(previousState).getModel();

        controller = new InventoryController(menu, previousState);
    }

    @Test
    public void testNavigateUp() throws IOException {
        controller.step(game, GUI.ACTION.UP, 0);

        verify(menu, times(1)).previousEntry();
    }

    @Test
    public void testNavigateDown() throws IOException {
        controller.step(game, GUI.ACTION.DOWN, 0);

        verify(menu, times(1)).nextEntry();
    }

    @Test
    public void testQuitReturnsToPreviousState() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(previousState);
    }

    @Test
    public void testInventoryKeyReturnsToPreviousState() throws IOException {
        controller.step(game, GUI.ACTION.INVENTORY, 0);

        verify(game, times(1)).setState(previousState);
    }

    @Test
    public void testSelectEquipmentEquipsAndReturns() throws IOException {
        Sword sword = new Sword("Test Sword", 5);
        Entry entry = Mockito.mock(Entry.class);

        when(menu.getSelectedItem()).thenReturn(sword);
        when(menu.getCurrentEntry()).thenReturn(entry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(hero, times(1)).setEquipped(sword);
        verify(questManager, times(1)).notify(any());
        verify(game, times(1)).setState(previousState);
    }

    @Test
    public void testSelectNonEquipmentDoesNotEquip() throws IOException {
        Resource resource = new Resource("Wood", 10);
        Entry entry = Mockito.mock(Entry.class);

        when(menu.getSelectedItem()).thenReturn(resource);
        when(menu.getCurrentEntry()).thenReturn(entry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(hero, never()).setEquipped(any());
        verify(game, never()).setState(any());
    }

    @Test
    public void testSelectNullItemDoesNothing() throws IOException {
        Entry entry = Mockito.mock(Entry.class);

        when(menu.getSelectedItem()).thenReturn(null);
        when(menu.getCurrentEntry()).thenReturn(entry);

        controller.step(game, GUI.ACTION.SELECT, 0);

        verify(hero, never()).setEquipped(any());
    }
}
