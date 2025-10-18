package com.droidbattle.droids;

import com.droidbattle.utils.ConsoleColors;
import java.util.List;

public class MedicDroid21B extends Droid {
    private int healCharges = 3;
    private final int healAmount = 30;

    public MedicDroid21B(String name) {
        super(name, 90, 10);
    }

    public boolean canHeal() {
        return healCharges > 0;
    }

    public void heal(Droid target) {
        if (canHeal()) {
            target.health += healAmount;
            if (target.health > target.maxHealth) {
                target.health = target.maxHealth;
            }
            this.healCharges--;
            System.out.printf(ConsoleColors.GREEN + "✨ Дроїд-медик %s вилікував %s на %d HP! (Залишилось зарядів: %d)\n" + ConsoleColors.RESET,
                    this.name, target.getName(), healAmount, this.healCharges);
        }
    }

    public Droid chooseAllyToHeal(List<Droid> allies) {
        Droid mostDamagedAlly = null;
        int lowestHealth = Integer.MAX_VALUE;

        for (Droid ally : allies) {
            if (ally.isAlive() && ally.getHealth() < ally.maxHealth && ally.getHealth() < lowestHealth) {
                lowestHealth = ally.getHealth();
                mostDamagedAlly = ally;
            }
        }
        return mostDamagedAlly;
    }

    @Override
    public void reset() {
        super.reset();
        this.healCharges = 3;
    }
}