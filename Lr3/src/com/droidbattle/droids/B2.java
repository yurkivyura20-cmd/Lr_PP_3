package com.droidbattle.droids;

import com.droidbattle.utils.ConsoleColors;

public class B2 extends Droid {
    private boolean defenseModeActive;

    public B2(String name) {
        super(name, 180, 12);
        this.defenseModeActive = false;
    }

    @Override
    public void takeDamage(int damage) {
        if (!defenseModeActive && this.health <= this.maxHealth / 2) {
            defenseModeActive = true;
            System.out.println(ConsoleColors.CYAN + "🛡️ " + this.name + " активував 'Енергетичний щит'!" + ConsoleColors.RESET);
        }

        if (defenseModeActive) {
            super.takeDamage((int) (damage * 0.7)); // Отримує на 30% менше шкоди
        } else {
            super.takeDamage(damage);
        }
    }

    @Override
    public void reset() {
        super.reset();
        this.defenseModeActive = false; // Скидаємо режим
    }
}