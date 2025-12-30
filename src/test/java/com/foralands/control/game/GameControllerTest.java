package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.ItemRegistry;
import com.foralands.model.game.items.Potion;
import com.foralands.states.DeathMenuState;
import com.foralands.states.InventoryState;
import com.foralands.states.PauseMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GameControllerTest {

    private GameController<HeroEnvironment> controller;
    private HeroEnvironment model;
    private Game game;
    private Hero hero;

    @BeforeEach
    void setUp() {
        model = mock(HeroEnvironment.class);
        hero = mock(Hero.class);
        when(model.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(mock(Position.class));
        when(hero.getInventory()).thenReturn(mock(Inventory.class));

        controller = new GameControllerStub(model);
        game = mock(Game.class);
    }

    @Test
    void testQuit() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);
        verify(game).setState(any(PauseMenuState.class));
    }

    @Test
    void testHeal() throws IOException {
        Inventory inventory = mock(Inventory.class);
        when(hero.getInventory()).thenReturn(inventory);
        when(inventory.hasItem(ItemRegistry.POTION_HEALTH)).thenReturn(true);
        Potion potion = mock(Potion.class);
        when(inventory.getItem(ItemRegistry.POTION_HEALTH)).thenReturn(potion);

        controller.step(game, GUI.ACTION.HEAL, 0);

        verify(potion).use(hero);
        verify(inventory).removeItem(ItemRegistry.POTION_HEALTH, 1);
    }

    @Test
    void testBuff() throws IOException {
        Inventory inventory = mock(Inventory.class);
        when(hero.getInventory()).thenReturn(inventory);
        when(inventory.hasItem(ItemRegistry.POTION_STRENGTH)).thenReturn(true);
        Potion potion = mock(Potion.class);
        when(inventory.getItem(ItemRegistry.POTION_STRENGTH)).thenReturn(potion);

        controller.step(game, GUI.ACTION.BUFF, 0);

        verify(potion).use(hero);
        verify(inventory).removeItem(ItemRegistry.POTION_STRENGTH, 1);
    }

    @Test
    void testOpenInventory() throws IOException {
        controller.step(game, GUI.ACTION.INVENTORY, 0);
        verify(game).setState(any(InventoryState.class));
    }

    @Test
    void testDeath() throws IOException {
        when(hero.getHealth()).thenReturn(0);
        controller.step(game, GUI.ACTION.NONE, 0);
        verify(game).setState(any(DeathMenuState.class));
    }

    static class GameControllerStub extends GameController<HeroEnvironment> {
        public GameControllerStub(HeroEnvironment model) {
            super(model);
        }

        @Override
        protected void handleAttack(Game game) {
        }
    }
}
