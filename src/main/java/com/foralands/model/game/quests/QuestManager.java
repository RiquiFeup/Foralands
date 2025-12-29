package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.GameEvent;
import java.util.ArrayList;
import java.util.List;

public class QuestManager {
    private final List<Quest> quests;

    public QuestManager() {
        quests = new ArrayList<>();

        Quest q1 = new CollectionQuest("Lumberjack", "Get 15 wood", "Wood", 15);
        quests.add(q1);

        Quest q2 = new CollectionQuest("Buyer", "Buy a wooden axe", "Wooden Axe", 1);
        q2.setPrerequisite(q1);
        quests.add(q2);

        Quest q3 = new EquipQuest("Preparation", "Equip the Axe", "Wooden Axe");
        q3.setPrerequisite(q2);
        quests.add(q3);

        Quest q4 = new CollectionQuest("Armed", "Buy a wooden sword", "Wooden Sword", 1);
        q4.setPrerequisite(q3);
        quests.add(q4);

        // Armed2 moved here (Island 1)
        Quest q7 = new EquipQuest("Armed2", "Equip a ws", "Wooden Sword");
        q7.setPrerequisite(q4);
        quests.add(q7);

        Quest q5 = new EnterDungeonQuest();
        q5.setPrerequisite(q7);
        quests.add(q5);

        Quest qCollector = new CollectorQuest();
        qCollector.setPrerequisite(q5);
        quests.add(qCollector);

        Quest q6 = new DungeonClearQuest();
        q6.setPrerequisite(q5);
        quests.add(q6);

        Quest q8 = new CollectionQuest("The Miner", "Get 15 rocks", "Stone", 15);
        q8.setPrerequisite(q6);
        quests.add(q8);

        Quest q9 = new CollectionQuest("Upgrade", "Buy a stone pickaxe", "Stone Pickaxe", 1);
        q9.setPrerequisite(q8);
        quests.add(q9);

        Quest q10 = new CollectionQuest("Heavy armement", "Buy a stone sword", "Stone Sword", 1);
        q10.setPrerequisite(q9);
        quests.add(q10);
    }

    public void notify(GameEvent event) {
        for (Quest q : quests) {
            if (!q.isLocked() && !q.isCompleted()) {
                q.onEvent(event);
            }
        }
    }

    public List<Quest> getQuests() {
        return quests;
    }

    public boolean isQuestCompleted(String questName) {
        for (Quest q : quests) {
            if (q.getName().equals(questName) && q.isCompleted()) {
                return true;
            }
        }
        return false;
    }
}