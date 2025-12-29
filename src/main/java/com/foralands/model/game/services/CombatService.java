package com.foralands.model.game.services;

import com.foralands.model.game.elements.Destructible;
import com.foralands.model.game.elements.Hero;
import com.foralands.model.game.elements.Interactable;
import com.foralands.model.game.elements.Lootable;
import com.foralands.model.game.items.Item;
import com.foralands.model.game.items.Tool;
import com.foralands.model.game.quests.events.ItemCollectedEvent;

public class CombatService {

    public boolean executeAttack(Destructible attacker, Destructible target) {
        int damage = calculateDamage(attacker, target);
        target.decreaseHealth(damage);

        if (target.isDestroyed()) {
            handleDeath(attacker, target);
            return true;
        }
        return false;
    }

    private int calculateDamage(Destructible attacker, Destructible target) {
        if (attacker instanceof Hero) {
            return ((Hero) attacker).getDamage(target);
        }
        return 5;
    }

    private void handleDeath(Destructible killer, Destructible victim) {
        if (killer instanceof Hero && victim instanceof Lootable) {
            Hero hero = (Hero) killer;
            Item loot = ((Lootable) victim).getLoot();

            if (loot != null) {
                hero.getInventory().add(loot);
                hero.getQuestManager().notify(new ItemCollectedEvent(
                        loot.getName(),
                        hero.getInventory().ResourceQuantity(loot.getName())
                ));
            }
        }
    }
}