package com.droidbattle.utils;

//Клас-утиліта, що зберігає ANSI escape-коди для кольорового виводу тексту в консоль
public class ConsoleColors {
    // Код для скидання кольору
    public static final String RESET = "\u001B[0m";

    // Звичайні кольори
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    // Сірий колір для промахів
    public static final String GRAY = "\u001B[90m";
}