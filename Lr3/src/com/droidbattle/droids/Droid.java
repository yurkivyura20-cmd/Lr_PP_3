package com.droidbattle.droids;

/**
 * Абстрактний базовий клас, що представляє будь-якого дроїда в грі.
 * Він слугує шаблоном для всіх конкретних типів дроїдів,
 * визначаючи їхні основні характеристики та поведінку.
 */

public abstract class Droid {
    protected String name;
    protected int health;
    protected int damage;
    protected final int maxHealth;

    public Droid(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.maxHealth = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    /**
     * Перевіряє, чи є дроїд ще живим.
     * @return true, якщо здоров'я більше 0, інакше false.
     */
    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Відновлює стан дроїда до початкового (повне здоров'я).
     */
    public void reset() {
        this.health = this.maxHealth;
    }

    public int performAttack() {
        return this.damage;
    }

    @Override
    public String toString() {
        return String.format("'%s' (%s | HP: %d, DMG: %d)", name, this.getClass().getSimpleName(), health, damage);
    }
}