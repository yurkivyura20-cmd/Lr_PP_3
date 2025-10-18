package com.droidbattle;

import com.droidbattle.battle.Battle;
import com.droidbattle.droids.*;
import com.droidbattle.utils.ConsoleColors; // Імпортуємо кольори
import com.droidbattle.utils.ScannerUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final List<Droid> createdDroids = new ArrayList<>();
    private final Scanner scanner = ScannerUtil.getScanner();
    private final Battle battle = new Battle();

    public void start() {
        while (true) {
            printMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1 -> createDroid();
                case 2 -> showCreatedDroids();
                case 3 -> start1v1Battle();
                case 4 -> startTeamBattle();
                case 5 -> System.out.println("Інфо: Бій автоматично записується у файл 'battle_log.txt' під час його проведення.");
                case 6 -> battle.replayLastBattle();
                case 7 -> showDroidDescriptions(); // <-- НОВИЙ ПУНКТ
                case 0 -> {
                    System.out.println("Вихід з програми.");
                    return;
                }
                default -> System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== МЕНЮ ГРИ 'БИТВА ДРОЇДІВ' =====");
        System.out.println("1. Створити дроїда");
        System.out.println("2. Показати список створених дроїдів");
        System.out.println("3. Запустити бій 1 на 1");
        System.out.println("4. Запустити бій команда на команду");
        System.out.println("5. Інформація про запис бою");
        System.out.println("6. Відтворити бій з файлу");
        System.out.println("7. Опис класів дроїдів");
        System.out.println("0. Вийти");
        System.out.print("Ваш вибір: ");
    }

    /**
     * Виводить короткий опис кожного класу дроїдів.
     */
    private void showDroidDescriptions() {
        System.out.println(ConsoleColors.CYAN + "\n--- ОПИС КЛАСІВ ДРОЇДІВ ---" + ConsoleColors.RESET);

        // HK-47
        System.out.println(ConsoleColors.YELLOW + "\n1. HK-47 (Вбивця)" + ConsoleColors.RESET);
        System.out.println("   Роль: Агресивний боєць, націлений на завдання максимальної шкоди.");
        System.out.println("   Характеристики: Висока шкода, середнє здоров'я.");
        System.out.println("   Особлива здатність: 'Критичний успіх!' - має шанс завдати подвійної шкоди.");

        // B2
        System.out.println(ConsoleColors.YELLOW + "\n2. B2 (Танк)" + ConsoleColors.RESET);
        System.out.println("   Роль: Приймає на себе удар, захищаючи союзників.");
        System.out.println("   Характеристики: Дуже високе здоров'я, але низька шкода.");
        System.out.println("   Особлива здатність: 'Енергетичний щит' - отримує менше шкоди, коли його здоров'я падає нижче 50%.");

        // IG-100
        System.out.println(ConsoleColors.YELLOW + "\n3. IG-100 (Асасин)" + ConsoleColors.RESET);
        System.out.println("   Роль: Спритний та невловимий боєць.");
        System.out.println("   Характеристики: Низьке здоров'я, але висока шкода та шанс ухилення.");
        System.out.println("   Особлива здатність: 'Контратака' - після успішного ухилення його наступна атака стає значно сильнішою.");

        // 2-1B
        System.out.println(ConsoleColors.YELLOW + "\n4. 2-1B (Медик)" + ConsoleColors.RESET);
        System.out.println("   Роль: Дроїд підтримки, що лікує союзників.");
        System.out.println("   Характеристики: Низькі бойові показники, але вміє лікувати.");
        System.out.println("   Особлива здатність: Може відновлювати здоров'я собі або пораненому союзнику кілька разів за бій.");

        System.out.println("\nНатисніть Enter, щоб повернутися до меню...");
        scanner.nextLine(); // Очікуємо на введення користувача, щоб він встиг прочитати
    }

    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void createDroid() {
        System.out.println("\n--- Створення дроїда ---");
        System.out.println("Виберіть тип дроїда:");
        System.out.println("1. HK-47 (Вбивця)");
        System.out.println("2. B2 (Танк)");
        System.out.println("3. IG-100 (Асасин)");
        System.out.println("4. 2-1B (Медик)");
        System.out.print("Ваш вибір: ");
        int type = getUserChoice();

        System.out.print("Введіть ім'я для дроїда: ");
        String name = scanner.nextLine();

        Droid newDroid = switch (type) {
            case 1 -> new HK47(name);
            case 2 -> new B2(name);
            case 3 -> new IG100(name);
            case 4 -> new MedicDroid21B(name);
            default -> null;
        };

        if (newDroid != null) {
            createdDroids.add(newDroid);
            System.out.println("Дроїд успішно створений: " + newDroid);
        } else {
            System.out.println("Невірний тип дроїда.");
        }
    }

    private void showCreatedDroids() {
        System.out.println("\n--- Список створених дроїдів ---");
        if(createdDroids.isEmpty()){
            System.out.println("Жодного дроїда ще не створено.");
            return;
        }
        for (int i = 0; i < createdDroids.size(); i++) {
            System.out.println((i + 1) + ". " + createdDroids.get(i));
        }
    }

    private void start1v1Battle(){
        if(createdDroids.size() < 2){
            System.out.println("Потрібно створити щонайменше двох дроїдів для бою.");
            return;
        }

        System.out.println("\n--- Вибір дроїдів для бою 1 на 1 ---");
        showCreatedDroids();

        System.out.print("Виберіть першого дроїда (введіть номер): ");
        int index1 = getUserChoice() - 1;
        System.out.print("Виберіть другого дроїда (введіть номер): ");
        int index2 = getUserChoice() - 1;

        if (isValidIndex(index1) && isValidIndex(index2) && index1 != index2) {
            battle.fight1v1(createdDroids.get(index1), createdDroids.get(index2));
        } else {
            System.out.println("Неправильний вибір дроїдів.");
        }
    }

    private void startTeamBattle() {
        if (createdDroids.size() < 2) {
            System.out.println("Потрібно створити щонайменше двох дроїдів для командного бою.");
            return;
        }

        List<Droid> team1 = new ArrayList<>();
        List<Droid> team2 = new ArrayList<>();
        List<Droid> availableDroids = new ArrayList<>(createdDroids);

        System.out.println("\n--- Формування команди 1 ---");
        formTeam(team1, availableDroids);

        System.out.println("\n--- Формування команди 2 ---");
        formTeam(team2, availableDroids);

        if (team1.isEmpty() || team2.isEmpty()) {
            System.out.println("Помилка: обидві команди повинні мати хоча б одного дроїда.");
            return;
        }

        battle.fightTeamVsTeam(team1, team2);
    }

    private void formTeam(List<Droid> team, List<Droid> availableDroids) {
        if(availableDroids.isEmpty()){
            System.out.println("Не залишилось доступних дроїдів для вибору.");
            return;
        }

        while(true) {
            System.out.println("\nДоступні дроїди для вибору:");
            for (int i = 0; i < availableDroids.size(); i++) {
                System.out.println((i + 1) + ". " + availableDroids.get(i));
            }
            System.out.print("Виберіть дроїда (введіть номер, або 0 щоб завершити формування): ");
            int choice = getUserChoice();

            if (choice == 0) break;

            int index = choice - 1;
            if (index >= 0 && index < availableDroids.size()) {
                team.add(availableDroids.remove(index));
                System.out.println("Дроїд доданий до команди.");
                if(availableDroids.isEmpty()) break;
            } else {
                System.out.println("Невірний номер.");
            }
        }
    }

    private boolean isValidIndex(int index){
        return index >= 0 && index < createdDroids.size();
    }
}