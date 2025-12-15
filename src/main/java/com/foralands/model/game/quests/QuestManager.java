package com.foralands.model.game.quests;

import com.foralands.model.game.quests.events.GameEvent;
import java.util.ArrayList;
import java.util.List;

public class QuestManager {
    private final List<Quest> quests;

    public QuestManager() {
        quests = new ArrayList<>();

        Quest q1 = new CollectionQuest("Lenhador", "Apanha 15 Madeiras", "Wood", 15);
        quests.add(q1);


        Quest q2 = new CollectionQuest("Comprador", "Compra um Machado", "Wooden Axe", 1);
        q2.setPrerequisite(q1);
        quests.add(q2);

        Quest q3 = new EquipQuest("Preparacao", "Equipa o Machado", "Wooden Axe");
        q3.setPrerequisite(q2);
        quests.add(q3);

        Quest q4 = new CollectionQuest("Armado", "Compra uma Espada", "Wooden Sword", 1);
        q4.setPrerequisite(q3);
        quests.add(q4);

        Quest q5 = new EnterDungeonQuest();
        q5.setPrerequisite(q4);
        quests.add(q5);

        Quest q6 = new DungeonClearQuest();
        q6.setPrerequisite(q5); 
        quests.add(q6);

        Quest q7 = new EquipQuest("Armado2", "Compra uma Espada", "Wooden Sword");
        q7.setPrerequisite(q6);
        quests.add(q7);
    }

    public void notify(GameEvent event) {
        for (Quest q : quests) {
            if (!q.isLocked() && !q.isCompleted()) {
                q.onEvent(event);
            }
        }
    }

    public List<Quest> getQuests() { return quests; }

    public boolean isQuestCompleted(String questName) {
        for (Quest q : quests) {
            if (q.getName().equals(questName) && q.isCompleted()) {
                return true;
            }
        }
        return false;
    }
}