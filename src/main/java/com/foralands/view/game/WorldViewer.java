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
        gui.drawRectangle(new Position(0, 0), gui.getWidth(), gui.getHeight(), "#202020", ' ');

        Hero hero = getModel().getHero();
        int screenW = gui.getWidth();
        int screenH = gui.getHeight();

        int hudHeight = 40;
        int viewHeight = screenH - hudHeight;

        int mapPixelW = getModel().getWidth() * SPRITE_SIZE;
        int mapPixelH = getModel().getHeight() * SPRITE_SIZE;

        int startX = (screenW - mapPixelW) / 2;
        int startY = (viewHeight - mapPixelH) / 2;


        if (mapPixelW > screenW) startX = 0;
        if (mapPixelH > viewHeight) startY = 0;

        Position offset = new Position(startX, startY);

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