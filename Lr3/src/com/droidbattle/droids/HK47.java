package com.droidbattle.droids;

import com.droidbattle.utils.ConsoleColors;
import java.util.Random;

public class HK47 extends Droid {
    private int specialAbilityCooldown;
    private final int COOLDOWN_TURNS = 3;

    public HK47(String name) {
        super(name, 100, 25);
        this.specialAbilityCooldown = 0;
    }

    @Override
    public int performAttack() {
        if (specialAbilityCooldown > 0) {
            specialAbilityCooldown--;
        }

        if (specialAbilityCooldown == 0 && new Random().nextDouble() < 0.5) { // 50% шанс
            System.out.println(ConsoleColors.YELLOW + "🎯 " + this.name + " активує 'Критичний успіх'!" + ConsoleColors.RESET);
            specialAbilityCooldown = COOLDOWN_TURNS; // Встановлюємо кулдаун (перезарядку)
            return this.damage * 2; // Подвійна шкода
        }

        return super.performAttack();
    }

    @Override
    public void reset() {
        super.reset();
        this.specialAbilityCooldown = 0; // Скидаємо кулдаун
    }
}