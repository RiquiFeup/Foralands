package com.foralands.model.game;

import com.foralands.model.Position;
import com.foralands.model.game.elements.Hero;

public interface HeroEnvironment {
    Hero getHero();

    boolean isEmpty(Position position);
}
