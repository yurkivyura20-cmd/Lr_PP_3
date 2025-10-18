package com.droidbattle.droids;

import com.droidbattle.utils.ConsoleColors;
import java.util.Random;

public class IG100 extends Droid {
    private final double evasionChance = 0.4;
    private boolean counterAttackReady;

    public IG100(String name) {
        super(name, 80, 20);
        this.counterAttackReady = false;
    }

    @Override
    public void takeDamage(int damage) {
        if (new Random().nextDouble() < evasionChance) {
            System.out.println(ConsoleColors.GRAY + "💨 " + this.name + " ухилився від атаки і готує контратаку!" + ConsoleColors.RESET);
            this.counterAttackReady = true;
        } else {
            super.takeDamage(damage);
        }
    }

    @Override
    public int performAttack() {
        if (counterAttackReady) {
            System.out.println(ConsoleColors.YELLOW + "⚔️ " + this.name + " проводить контратаку!" + ConsoleColors.RESET);
            counterAttackReady = false; // Використовуємо заряд контратаки
            return (int) (super.performAttack() * 1.5); // +50% шкоди
        }
        return super.performAttack();
    }

    @Override
    public void reset() {
        super.reset();
        this.counterAttackReady = false; // Скидаємо готовність
    }
}