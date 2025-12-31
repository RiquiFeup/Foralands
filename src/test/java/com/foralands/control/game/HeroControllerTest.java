package com.foralands.control.game;

import com.foralands.Application.Game;
import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.Portal;
import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Tree;
import com.foralands.model.game.generation.WorldGenerator;
import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.quests.QuestManager;
import com.foralands.states.DungeonState;
import com.foralands.states.ShopState;
import com.foralands.states.WinMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class HeroControllerTest {

    private HeroController controller;
    private Island island;
    private Hero hero;
    private Game game;
    private Inventory inventory;
    private QuestManager questManager;
    private Portal portal;

    @BeforeEach
    public void setUp() {
        WorldGenerator emptyGenerator = mock(WorldGenerator.class);
        Island realIsland = new Island(20, 15, emptyGenerator);
        island = spy(realIsland);

        Hero realHero = realIsland.getHero();
        hero = spy(realHero);
        doReturn(hero).when(island).getHero();

        questManager = mock(QuestManager.class);
        doReturn(questManager).when(hero).getQuestManager();

        inventory = mock(Inventory.class);
        doReturn(inventory).when(hero).getInventory();

        game = mock(Game.class);

        controller = new HeroController(island);
    }

    @Test
    public void testConstructor() {
        assertNotNull(controller);
        assertEquals(island, controller.getModel());
    }

    @Test
    public void testMoveUp() throws IOException {
        hero.setPosition(new Position(5, 5));
        Position startPos = hero.getPosition();
        controller.step(game, GUI.ACTION.UP, 0);

        assertEquals(startPos.getUp(), hero.getPosition());
        assertEquals(Hero.Direction.UP, hero.getDirection());
    }

    @Test
    public void testMoveDown() throws IOException {
        hero.setPosition(new Position(5, 5));
        Position startPos = hero.getPosition();
        controller.step(game, GUI.ACTION.DOWN, 0);

        assertEquals(startPos.getDown(), hero.getPosition());
        assertEquals(Hero.Direction.DOWN, hero.getDirection());
    }

    @Test
    public void testMoveLeft() throws IOException {
        hero.setPosition(new Position(5, 5));
        Position startPos = hero.getPosition();
        controller.step(game, GUI.ACTION.LEFT, 0);

        assertEquals(startPos.getLeft(), hero.getPosition());
        assertEquals(Hero.Direction.LEFT, hero.getDirection());
    }

    @Test
    public void testMoveRight() throws IOException {
        hero.setPosition(new Position(5, 5));
        Position startPos = hero.getPosition();
        controller.step(game, GUI.ACTION.RIGHT, 0);

        assertEquals(startPos.getRight(), hero.getPosition());
        assertEquals(Hero.Direction.RIGHT, hero.getDirection());
    }

    @Test
    public void testMoveBlocked() throws IOException {
        Position currentPos = new Position(5, 5);
        Position nextPos = currentPos.getUp();
        hero.setPosition(currentPos);

        doReturn(false).when(island).isWalkable(nextPos);

        controller.step(game, GUI.ACTION.UP, 0);

        assertEquals(currentPos, hero.getPosition());
        assertEquals(Hero.Direction.UP, hero.getDirection());
    }

    @Test
    public void testQuitOpensPauseMenu() throws IOException {
        controller.step(game, GUI.ACTION.QUIT, 0);

        verify(game, times(1)).setState(any());
    }

    @Test
    public void testOpenShop() throws IOException {
        controller.openShop(game);
        verify(game, times(1)).setState(any(ShopState.class));
    }

    @Test
    public void testEnterDungeon() throws IOException {
        Portal portal = new Portal(new Position(6, 5));
        doReturn(portal).when(island).getBoat();

        hero.setPosition(new Position(5, 5));

        when(questManager.isQuestCompleted("Armed2")).thenReturn(true);
        when(questManager.isQuestCompleted("Dungeon Cleared")).thenReturn(false);

        controller.handleAttack(game);

        verify(game, times(1)).setState(any(DungeonState.class));
    }

    @Test
    public void testToggleQuests() throws IOException {
        boolean before = island.areQuestsVisible();
        controller.step(game, GUI.ACTION.TOGGLE_QUESTS, 0);

        assertEquals(!before, island.areQuestsVisible());
    }

    @Test
    public void testAttackTriggersHeroAttack() throws IOException {
        controller.step(game, GUI.ACTION.ATTACK, 0);

        assertTrue(hero.isAttacking());
    }

    @Test
    public void testAttackDestructible() throws IOException {
        hero.setPosition(new Position(10, 10));
        hero.setDirection(Hero.Direction.UP);
        Tree tree = new Tree(10, 9);
        island.addDestructible(tree);

        int initialHealth = tree.getHealth();

        controller.handleAttack(game);

        assertTrue(tree.getHealth() < initialHealth);
    }

    @Test
    public void testAttackDestroyRemovesDestructible() throws IOException {
        hero.setPosition(new Position(10, 10));
        hero.setDirection(Hero.Direction.UP);
        Tree tree = new Tree(10, 9);

        tree.decreaseHealth(tree.getHealth() - 1);

        island.addDestructible(tree);

        controller.handleAttack(game);

        assertFalse(island.getDestructibles().contains(tree));
    }

    @Test
    public void testOpenInventory() throws IOException {
        controller.step(game, GUI.ACTION.INVENTORY, 0);

        verify(game, times(1)).setState(any());
    }

    @Test
    public void testNoneActionDoesNotMove() throws IOException {
        Position startPos = hero.getPosition();
        controller.step(game, GUI.ACTION.NONE, 0);
        assertEquals(startPos, hero.getPosition());
    }

    @Test
    public void testCheckWinTrigger() throws IOException {
        controller.onStep(game, GUI.ACTION.NONE, 0);

        verify(game, never()).setState(any(WinMenuState.class));

        when(questManager.isQuestCompleted("Heavy armement")).thenReturn(true);

        controller.onStep(game, GUI.ACTION.NONE, 0);
        verify(game).setState(any(WinMenuState.class));
    }
}
