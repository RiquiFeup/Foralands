package com.foralands.states;

import com.foralands.control.Controller;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.view.Viewer;
import com.foralands.view.game.GameViewer;

public class DungeonState extends State<Dungeon> {

    public DungeonState(Dungeon dungeon) {
        super(dungeon);
    }

    @Override
    protected Viewer<Dungeon> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Dungeon> getController() {
        return new DungeonController(getModel());
    }
}
