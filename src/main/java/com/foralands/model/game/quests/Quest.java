package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.GameEvent;

public abstract class Quest implements QuestObserver {
    private final String name;
    protected String description;
    private boolean completed;
    private Quest prerequisite;
    private final QuestScope scope;

    public Quest(String name, String description, QuestScope scope) {
        this.name = name;
        this.description = description;
        this.completed = false;
        this.prerequisite = null;
        this.scope = scope;
    }

    public Quest(String name, String description) {
        this(name, description, QuestScope.ISLAND);
    }

    public QuestScope getScope() {
        return scope;
    }

    public void setPrerequisite(Quest prerequisite) {
        this.prerequisite = prerequisite;
    }

    public boolean isLocked() {
        return prerequisite != null && !prerequisite.isCompleted();
    }

    public void complete() {
        if (!completed && !isLocked()) {
            this.completed = true;
        }
    }

    protected boolean canProcessEvent() {
        return !completed && !isLocked();
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public abstract void onEvent(GameEvent event);
}