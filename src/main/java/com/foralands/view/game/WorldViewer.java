package com.foralands.view.game;

import com.foralands.gui.GUI;
import com.foralands.model.Position;
import com.foralands.model.game.HeroEnvironment;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.quests.QuestScope;
import com.foralands.view.Viewer;

public abstract class WorldViewer<T extends HeroEnvironment> extends Viewer<T> {

    protected static final int SPRITE_SIZE = 8;
    protected final HUDViewer hudViewer = new HUDViewer();
    protected final QuestViewer questViewer = new QuestViewer();

    public WorldViewer(T model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        Hero hero = getModel().getHero();
        int screenW = gui.getWidth();
        int screenH = gui.getHeight();

        int hudHeight = 40;
        int viewHeight = screenH - hudHeight;

        int cameraX = (hero.getPosition().getX() * SPRITE_SIZE) - (screenW / 2);
        int cameraY = (hero.getPosition().getY() * SPRITE_SIZE) - (viewHeight / 2);

        int mapW = getModel().getWidth() * SPRITE_SIZE;
        int mapH = getModel().getHeight() * SPRITE_SIZE;

        if (mapW > screenW) cameraX = Math.max(0, Math.min(cameraX, mapW - screenW));
        else cameraX = -(screenW - mapW) / 2;

        if (mapH > viewHeight) cameraY = Math.max(0, Math.min(cameraY, mapH - viewHeight));
        else cameraY = -(viewHeight - mapH) / 2;

        Position offset = new Position(-cameraX, -cameraY);

        gui.drawRectangle(new Position(0, 0), screenW, viewHeight, "#202020", ' ');

        drawWorld(gui, offset, screenW, viewHeight);

        gui.drawRectangle(new Position(0, viewHeight), screenW, hudHeight, "#000000", ' ');
        hudViewer.draw(hero, gui, "#76dfff", "#FFFFFF");

        if (getModel().areQuestsVisible()) {
            questViewer.draw(gui, hero.getQuestManager(), screenW, getQuestScope());
        }
    }

    protected abstract void drawWorld(GUI gui, Position offset, int screenW, int screenH);

    protected abstract QuestScope getQuestScope();
}