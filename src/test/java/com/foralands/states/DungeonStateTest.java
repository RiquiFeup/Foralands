package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.game.DungeonController;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.view.Viewer;
import com.foralands.view.game.GameViewer;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DungeonStateTest {

    @Test
    public void testGetViewer() {
        Dungeon dungeon = Mockito.mock(Dungeon.class);
        DungeonState state = new DungeonState(dungeon);

        Viewer<Dungeon> viewer = state.getViewer();
        assertTrue(viewer instanceof GameViewer);
    }

    @Test
    public void testGetController() {
        Dungeon dungeon = Mockito.mock(Dungeon.class);

        com.foralands.model.game.elements.Hero hero = Mockito.mock(com.foralands.model.game.elements.Hero.class);
        com.foralands.model.game.quests.QuestManager questManager = Mockito
                .mock(com.foralands.model.game.quests.QuestManager.class);

        Mockito.when(dungeon.getHero()).thenReturn(hero);
        Mockito.when(hero.getQuestManager()).thenReturn(questManager);
        Mockito.when(questManager.getQuests()).thenReturn(java.util.Collections.emptyList());

        DungeonState state = new DungeonState(dungeon);

        Controller<Dungeon> controller = state.getController();
        assertTrue(controller instanceof DungeonController);
    }
}
