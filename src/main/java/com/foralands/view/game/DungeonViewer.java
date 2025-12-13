package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.view.Viewer;
import com.foralands.view.elements.HeroViewer;

public class DungeonViewer extends Viewer<Dungeon> {

    private final HeroViewer heroViewer = new HeroViewer();

    public DungeonViewer(Dungeon dungeon) {
        super(dungeon);
    }

    @Override
    public void drawElements(GUI gui) {
        drawDungeon(getModel(), gui);
    }

    public void drawDungeon(Dungeon dungeon, GUI gui) {
        String backgroundColor = "#6e6e6e";
        drawVoidBackground(gui, dungeon.getWidth(), dungeon.getHeight());
        drawGround(dungeon, gui, backgroundColor);
        heroViewer.drawElement(dungeon.getHero(), gui, backgroundColor);
    }

    private void drawVoidBackground(GUI gui, int width, int height) {
        gui.drawRectangle(
                new Position(0, 0),
                width,
                height,
                "#202020",
                ' ');
    }

    private void drawGround(Dungeon dungeon, GUI gui, String backgroundColor) {
        for (int y = 0; y < dungeon.getHeight(); y++) {
            for (int x = 0; x < dungeon.getWidth(); x++) {

                Position p = new Position(x, y);

                if (dungeon.getBlockedTiles(p)) {
                    gui.drawText(p, "#", "#bfbfbf", backgroundColor);
                } else if (dungeon.getChests(p)) {
                    gui.drawText(p, "▣", "#FFD700", backgroundColor);
                } else if (dungeon.getFloorTiles(p)) {
                    gui.drawText(p, " ", backgroundColor, backgroundColor);
                }
            }
        }
    }
}