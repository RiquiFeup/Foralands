package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.dungeon.Dungeon;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.Viewer;
import com.foralands.view.elements.BoatViewer;
import com.foralands.view.elements.HeroViewer;
import com.foralands.view.elements.MonsterViewer;
import com.foralands.model.game.elements.Monster;
import com.foralands.model.game.elements.Hero;

public class DungeonViewer extends Viewer<Dungeon> {

    private static final int SPRITE_SIZE = 8;
    private final BoatViewer boatViewer = new BoatViewer();
    private final HeroViewer heroViewer = new HeroViewer();
    private final MonsterViewer monsterViewer = new MonsterViewer();
    private final HUDViewer hudViewer = new HUDViewer();
    private final QuestViewer questViewer = new QuestViewer();


    private String[][] backgroundSpriteCache;
    private boolean cacheInitialized = false;

    public DungeonViewer(Dungeon dungeon) {
        super(dungeon);
    }

    private void initializeCache(Dungeon dungeon) {
        backgroundSpriteCache = new String[dungeon.getWidth()][dungeon.getHeight()];
        for (int x = 0; x < dungeon.getWidth(); x++) {
            for (int y = 0; y < dungeon.getHeight(); y++) {
                Position p = new Position(x, y);
                if (dungeon.getBlockedTiles(p)) {
                    int var = (x + y) % 3;
                    backgroundSpriteCache[x][y] = "resources/dungeon/wall/stone_" + (var + 1) + ".png";
                } else if (dungeon.getFloorTiles(p)) {
                    backgroundSpriteCache[x][y] = ((x + y) % 2 == 0)
                            ? "resources/dungeon/floor/dungeon_dark_floor_1.png"
                            : "resources/dungeon/floor/dungeon_dark_floor_4.png";
                }
            }
        }
        cacheInitialized = true;
    }

    @Override
    public void drawElements(GUI gui) {
        if (!cacheInitialized)
            initializeCache(getModel());

        Hero hero = getModel().getHero();
        int screenW = gui.getWidth();
        int screenH = gui.getHeight();

        int hudHeight = 40;
        int viewHeight = screenH - hudHeight;


        int cameraX = (hero.getPosition().getX() * SPRITE_SIZE) - (screenW / 2);
        int cameraY = (hero.getPosition().getY() * SPRITE_SIZE) - (viewHeight / 2);

        int mapPixelW = getModel().getWidth() * SPRITE_SIZE;
        int mapPixelH = getModel().getHeight() * SPRITE_SIZE;

        if (mapPixelW > screenW) {
            cameraX = Math.max(0, Math.min(cameraX, mapPixelW - screenW));
        } else {
            cameraX = -(screenW - mapPixelW) / 2;
        }

        if (mapPixelH > viewHeight) {
            cameraY = Math.max(0, Math.min(cameraY, mapPixelH - viewHeight));
        } else {
            cameraY = -(viewHeight - mapPixelH) / 2;
        }

        Position offset = new Position(-cameraX, -cameraY);


        gui.drawRectangle(new Position(0, 0), screenW, viewHeight, "#202020", ' ');

        drawVisibleTiles(getModel(), gui, offset, screenW, viewHeight);

        for (var chest : getModel().getChests()) {
            drawSpriteIfVisible(gui, offset, chest.getPosition(),
                    chest.isOpened() ? null : "resources/dungeon/chest/deco_crate_1.png",
                    chest.isOpened() ? "#8B4513" : null);
        }

        for (Monster m : getModel().getMonsters())
            monsterViewer.drawSpriteElement(m, gui, offset);
        if (getModel().getBoat() != null)
            boatViewer.drawSpriteElement(getModel().getBoat(), gui, offset);

        Position attackPos = hero.getPosition();
        switch (hero.getDirection()) {
            case UP:
                attackPos = attackPos.getUp();
                break;
            case DOWN:
                attackPos = attackPos.getDown();
                break;
            case LEFT:
                attackPos = attackPos.getLeft();
                break;
            case RIGHT:
                attackPos = attackPos.getRight();
                break;
        }
        boolean canAttack = getModel().getFloorTiles(attackPos);
        heroViewer.drawSpriteElement(hero, gui, "dungeon", offset, canAttack);

        hudViewer.draw(hero, gui, "#202020", "#FFFFFF");

        if (getModel().areQuestsVisible()) {
            questViewer.draw(gui, hero.getQuestManager(), screenW, QuestScope.DUNGEON);
        }
    }

    private void drawVisibleTiles(Dungeon dungeon, GUI gui, Position offset, int screenW, int screenH) {
        int startCol = Math.max(0, -offset.getX() / SPRITE_SIZE);
        int endCol = Math.min(dungeon.getWidth(), (-offset.getX() + screenW) / SPRITE_SIZE + 1);
        int startRow = Math.max(0, -offset.getY() / SPRITE_SIZE);
        int endRow = Math.min(dungeon.getHeight(), (-offset.getY() + screenH) / SPRITE_SIZE + 1);

        for (int x = startCol; x < endCol; x++) {
            for (int y = startRow; y < endRow; y++) {
                String sprite = backgroundSpriteCache[x][y];
                if (sprite != null) {
                    Position p = new Position(offset.getX() + x * SPRITE_SIZE, offset.getY() + y * SPRITE_SIZE);
                    gui.drawSprite(p, sprite);
                }
            }
        }
    }

    private void drawSpriteIfVisible(GUI gui, Position offset, Position objPos, String sprite, String colorFallback) {
        Position screenPos = new Position(
                offset.getX() + objPos.getX() * SPRITE_SIZE,
                offset.getY() + objPos.getY() * SPRITE_SIZE);

        if (screenPos.getX() + SPRITE_SIZE >= 0 && screenPos.getX() < gui.getWidth() &&
                screenPos.getY() + SPRITE_SIZE >= 0 && screenPos.getY() < gui.getHeight()) {

            if (sprite != null)
                gui.drawSprite(screenPos, sprite);
            else if (colorFallback != null)
                gui.drawRectangle(screenPos, SPRITE_SIZE, SPRITE_SIZE, colorFallback, ' ');
        }
    }
}