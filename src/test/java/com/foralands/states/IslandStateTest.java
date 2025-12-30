package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.control.game.IslandController;
import com.foralands.model.game.Island;
import com.foralands.view.Viewer;
import com.foralands.view.game.GameViewer;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class IslandStateTest {

    @Test
    public void testGetViewer() {
        Island island = Mockito.mock(Island.class);
        IslandState state = new IslandState(island);

        Viewer<Island> viewer = state.getViewer();
        assertTrue(viewer instanceof GameViewer);
    }

    @Test
    public void testGetController() {
        Island island = Mockito.mock(Island.class);
        IslandState state = new IslandState(island);

        Controller<Island> controller = state.getController();
        assertTrue(controller instanceof IslandController);
    }
}
