package com.droidbattle.battle;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

//Клас для ведення логу бою. Відповідає за запис усіх подій битви у текстовий файл
public class BattleLogger {
    //Шлях до файлу, в якому зберігатиметься лог
    private final String filePath;

    public BattleLogger(String filePath) {
        this.filePath = filePath;
    }

    public void startNewLog() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, StandardCharsets.UTF_8))) {
            writer.print(""); // Очищуємо файл
        } catch (IOException e) {
            System.err.println("Помилка очищення файлу логу: " + e.getMessage());
        }
    }

    public void log(String message) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, StandardCharsets.UTF_8, true))) {
            writer.println(message);
        } catch (IOException e) {
            System.err.println("Не вдалося записати лог у файл: " + e.getMessage());
        }
    }

    public void replay() {
        System.out.println("\n--- Відтворення останнього бою з файлу ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                Thread.sleep(300);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Файл логу не знайдено. Спочатку проведіть бій.");
        } catch (IOException | InterruptedException e) {
            System.err.println("Помилка читання файлу логу: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        System.out.println("--- Відтворення завершено ---\n");
    }
}