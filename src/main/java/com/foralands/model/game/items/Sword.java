package com.foralands.model.game.items;

import com.foralands.model.game.elements.Destructible;

public class Sword extends Tool {
    public Sword(String name, int damage) {
        super(name, damage);
    }

    @Override
    public int calculateDamageAgainst(Destructible target) {
        // Exemplo: Se o alvo for um Monstro, dá dano a dobrar
        // if (target instanceof Monster) {
        //     return getDamage() * 2;
        // }

        // Se não for nada especial, usa o comportamento retorna o dano normal
        return super.calculateDamageAgainst(target);
    }
}