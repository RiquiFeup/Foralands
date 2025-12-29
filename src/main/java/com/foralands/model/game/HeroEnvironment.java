package com.foralands.model.game;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public interface HeroEnvironment {
    int getWidth();
    int getHeight();
    Hero getHero();
    boolean isEmpty(Position position);
    boolean isWalkable(Position position);
    void toggleQuests();
    boolean areQuestsVisible();
}