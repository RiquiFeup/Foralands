package com.foralands.model.game.quests;

import com.foralands.model.game.items.Inventory;
import com.foralands.model.game.items.Sword;

import java.util.ArrayList;
import java.util.List;

public class QuestManager {

    private final List<Quest> quests;
    private int currentQuest;

    public QuestManager() {
        quests = new ArrayList<>();
        currentQuest = 0;

        quests.add(new Quest(
                "Mãos à obra",
                "Recolhe 10 unidades de madeira"
        ));

        quests.add(new Quest(
                "Preparar Viagem",
                "Cria uma espada de madeira"
        ));
    }

    public Quest getCurrentQuest() {
        if (currentQuest >= quests.size()) return null;
        return quests.get(currentQuest);
    }

    public boolean isQuestCompleted(int index) {
        return index < quests.size() && quests.get(index).isCompleted();
    }

    public void checkWoodCollected(Inventory inventory) {
        if (currentQuest != 0) return;

        int wood = inventory.ResourceQuantity("Wood");
        if (wood >= 10) {
            quests.get(0).complete();
            currentQuest++;
        }
    }


    public void checkSwordCrafted(Object item) {
        if (currentQuest != 1) return;

        if (item instanceof Sword) {
            quests.get(1).complete();
            currentQuest++;
        }
    }

    public boolean isSwordUnlocked() {
        return isQuestCompleted(0);
    }

    public boolean isBoatUnlocked() {
        return isQuestCompleted(1);
    }
}
