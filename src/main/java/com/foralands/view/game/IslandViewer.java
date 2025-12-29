package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.Island;
import com.foralands.model.game.elements.*;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.Viewer;
import com.foralands.view.elements.*;

public class IslandViewer extends Viewer<Island> {

    private static final int SPRITE_SIZE = 8;

    private final HeroViewer heroViewer = new HeroViewer();
    private final TreeViewer treeViewer = new TreeViewer();
    private final RockViewer rockViewer = new RockViewer();
    private final BoatViewer boatViewer = new BoatViewer();
    private final HUDViewer hudViewer = new HUDViewer();
    private final QuestViewer questViewer = new QuestViewer();

    private String[][] backgroundSpriteCache;
    private boolean cacheInitialized = false;

    public IslandViewer(Island island) {
        super(island);
    }

    private void initializeCache(Island island) {
        backgroundSpriteCache = new String[island.getWidth()][island.getHeight()];

        int landStartX = Island.PADDING_X;
        int landEndX = island.getWidth() - Island.PADDING_X;
        int landStartY = Island.PADDING_Y;
        int landEndY = island.getHeight() - Island.PADDING_Y;

        for (int x = 0; x < island.getWidth(); x++) {
            for (int y = 0; y < island.getHeight(); y++) {

                if (x < landStartX || x >= landEndX || y < landStartY || y >= landEndY) {
                    backgroundSpriteCache[x][y] = "resources/island/water/water_light.png";
                    continue;
                }

                int v = (x + y) % 7;
                if (v == 0)
                    backgroundSpriteCache[x][y] = "resources/island/grass/grass_flowers.png";
                else if (v % 5 == 0)
                    backgroundSpriteCache[x][y] = "resources/island/grass/grass_green_3.png";
                else
                    backgroundSpriteCache[x][y] = "resources/island/grass/grass_green_2.png";

            }
        }
        cacheInitialized = true;
    }

    @Override
    public void drawElements(GUI gui) {
        if (!cacheInitialized) initializeCache(getModel());

        int screenW = gui.getWidth();
        int screenH = gui.getHeight();


        int hudHeight = 25;
        int viewHeight = screenH - hudHeight;

        Hero hero = getModel().getHero();

        int cameraX = (hero.getPosition().getX() * SPRITE_SIZE) - (screenW / 2);
        int cameraY = (hero.getPosition().getY() * SPRITE_SIZE) - (viewHeight / 2);


        int mapW = getModel().getWidth() * SPRITE_SIZE;
        int mapH = getModel().getHeight() * SPRITE_SIZE;

        if (mapW > screenW)
            cameraX = Math.max(0, Math.min(cameraX, mapW - screenW));
        else
            cameraX = -(screenW - mapW) / 2;

        if (mapH > viewHeight)
            cameraY = Math.max(0, Math.min(cameraY, mapH - viewHeight));
        else
            cameraY = -(viewHeight - mapH) / 2;

        Position offset = new Position(-cameraX, -cameraY);

        gui.drawRectangle(new Position(0, 0), screenW, viewHeight, "#202020", ' ');


        drawVisibleTiles(getModel(), gui, offset, screenW, viewHeight);

        for (Destructible d : getModel().getDestructibles()) {
            if (d instanceof Tree)
                drawIfVisible(gui, offset, d, treeViewer, viewHeight);
            else if (d instanceof Rock)
                drawIfVisible(gui, offset, d, rockViewer, viewHeight);
        }

        if (getModel().getBoat() != null)
            boatViewer.drawSpriteElement(getModel().getBoat(), gui, offset);


        boolean isInsideLandX = hero.getPosition().getX() >= Island.PADDING_X
                && hero.getPosition().getX() < getModel().getWidth() - Island.PADDING_X;
        boolean isInsideLandY = hero.getPosition().getY() >= Island.PADDING_Y
                && hero.getPosition().getY() < getModel().getHeight() - Island.PADDING_Y;

        heroViewer.drawSpriteElement(hero, gui, "island", offset, isInsideLandX && isInsideLandY);


        gui.drawRectangle(new Position(0, viewHeight), screenW, hudHeight, "#000000", ' ');
        hudViewer.draw(hero, gui, "#76dfff", "#FFFFFF");

        if (getModel().areQuestsVisible()) {
            questViewer.draw(gui, hero.getQuestManager(), screenW, QuestScope.ISLAND);
        }
    }


    private void drawVisibleTiles(Island island, GUI gui, Position offset, int screenW, int screenH) {
        int startX = Math.max(0, -offset.getX() / SPRITE_SIZE);
        int endX = Math.min(island.getWidth(), (-offset.getX() + screenW) / SPRITE_SIZE + 1);
        int startY = Math.max(0, -offset.getY() / SPRITE_SIZE);
        int endY = Math.min(island.getHeight(), (-offset.getY() + screenH) / SPRITE_SIZE + 1);

        for (int y = startY; y < endY; y++) {
            for (int x = startX; x < endX; x++) {
                String sprite = backgroundSpriteCache[x][y];
                if (sprite != null) {
                    gui.drawSprite(new Position(offset.getX() + x * SPRITE_SIZE, offset.getY() + y * SPRITE_SIZE),
                            sprite);
                }
            }
        }
    }

    private <T extends com.foralands.model.game.elements.Element> void drawIfVisible(GUI gui, Position offset,
                                                                                     T element, Object viewer, int viewH) {
        Position pos = element.getPosition();
        int screenY = offset.getY() + pos.getY() * SPRITE_SIZE;

        if (screenY < viewH + SPRITE_SIZE && screenY > -SPRITE_SIZE) {
            if (viewer instanceof TreeViewer)
                ((TreeViewer) viewer).drawSpriteElement((Tree) element, gui, offset);
            else if (viewer instanceof RockViewer)
                ((RockViewer) viewer).drawSpriteElement((Rock) element, gui, offset);
        }
    }
}