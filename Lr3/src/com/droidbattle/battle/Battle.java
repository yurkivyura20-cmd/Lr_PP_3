package com.droidbattle.battle;

import com.droidbattle.droids.Droid;
import com.droidbattle.droids.MedicDroid21B;
import com.droidbattle.utils.ConsoleColors;

import java.util.List;
import java.util.Random;

//Клас, що відповідає за логіку проведення боїв.
public class Battle {

    //Об'єкт для запису ходу бою у файл.
    private final BattleLogger logger;
    //Генератор випадкових чисел для таких подій, як шанс влучання, активація здібностей тощо.
    private final Random random = new Random();

    //Ініціалізує логер для запису бою
    public Battle() {
        this.logger = new BattleLogger("battle_log.txt");
    }

    //Перевіряє, чи була атака успішною.
    private boolean canHit() {
        // 85% шанс на влучання.
        return random.nextDouble() <= 0.85;
    }

    public void fight1v1(Droid d1, Droid d2) {
        d1.reset();
        d2.reset();

        logger.startNewLog();
        String fightHeader = String.format("--- Дуель: %s vs %s ---", d1.getName(), d2.getName());
        System.out.println(ConsoleColors.PURPLE + fightHeader + ConsoleColors.RESET);
        logger.log(fightHeader);

        Droid attacker = d1;
        Droid defender = d2;
        int round = 1;

        while (d1.isAlive() && d2.isAlive()) {
            String roundHeader = "\n--- Раунд " + round + " ---";
            System.out.println(ConsoleColors.CYAN + roundHeader + ConsoleColors.RESET);
            logger.log(roundHeader);

            if (canHit()) {
                int damage = attacker.performAttack();
                String damageLog = String.format("💥 %s атакує %s і завдає ", attacker.getName(), defender.getName());
                System.out.print(damageLog);
                logger.log(damageLog);

                defender.takeDamage(damage);

                String resultLog = String.format(ConsoleColors.RED + "%d шкоди" + ConsoleColors.RESET + ". У %s залишилось %d HP.",
                        damage, defender.getName(), defender.getHealth());
                System.out.println(resultLog);
                logger.log(String.format("%d шкоди. У %s залишилось %d HP.", damage, defender.getName(), defender.getHealth()));

            } else {
                String logEntry = String.format(ConsoleColors.GRAY + "💨 %s промахнувся по %s!" + ConsoleColors.RESET, attacker.getName(), defender.getName());
                System.out.println(logEntry);
                logger.log(String.format("💨 %s промахнувся по %s!", attacker.getName(), defender.getName()));
            }

            if (!defender.isAlive()) break;

            Droid temp = attacker;
            attacker = defender;
            defender = temp;
            round++;

            try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }

        Droid winner = d1.isAlive() ? d1 : d2;
        String result = "\n--- 🏆 Переможець: " + winner.getName() + " ---";
        System.out.println(ConsoleColors.GREEN + result + ConsoleColors.RESET);
        logger.log(result);
    }

    public void fightTeamVsTeam(List<Droid> team1, List<Droid> team2) {
        team1.forEach(Droid::reset);
        team2.forEach(Droid::reset);

        logger.startNewLog();
        System.out.println(ConsoleColors.PURPLE + "\n--- Командний бій розпочато! ---" + ConsoleColors.RESET);
        logger.log("--- Командний бій розпочато! ---");
        System.out.println("Команда 1: " + getTeamNames(team1));
        System.out.println("Команда 2: " + getTeamNames(team2));

        int round = 1;
        while (isTeamAlive(team1) && isTeamAlive(team2)) {
            String roundHeader = "\n" + "=".repeat(10) + " РАУНД " + round + " " + "=".repeat(10);
            System.out.println(ConsoleColors.CYAN + roundHeader + ConsoleColors.RESET);
            logger.log(roundHeader);

            System.out.println(ConsoleColors.BLUE + "\n--- Хід Команди 1 ---" + ConsoleColors.RESET);
            logger.log("--- Хід Команди 1 ---");
            performTeamTurn(team1, team2);
            if (!isTeamAlive(team2)) break;

            System.out.println(ConsoleColors.BLUE + "\n--- Хід Команди 2 ---" + ConsoleColors.RESET);
            logger.log("--- Хід Команди 2 ---");
            performTeamTurn(team2, team1);

            round++;
            try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }

        List<Droid> winningTeam = isTeamAlive(team1) ? team1 : team2;
        String result = "\n--- 🏆 Перемогла команда: " + getTeamNames(winningTeam) + " ---";
        System.out.println(ConsoleColors.GREEN + result + ConsoleColors.RESET);
        logger.log(result);
    }

    //Симулює хід однієї команди. Кожен живий дроїд команди виконує одну дію.
    private void performTeamTurn(List<Droid> attackingTeam, List<Droid> defendingTeam) {
        for (Droid attacker : attackingTeam) {
            if (!attacker.isAlive() || !isTeamAlive(defendingTeam)) continue;

            if (attacker instanceof MedicDroid21B medic && medic.canHeal() && random.nextDouble() < 0.6) {
                Droid allyToHeal = medic.chooseAllyToHeal(attackingTeam);
                if (allyToHeal != null) {
                    medic.heal(allyToHeal);
                    logger.log(String.format("✨ Медик %s вилікував %s.", medic.getName(), allyToHeal.getName()));
                    continue;
                }
            }

            Droid target = getRandomAliveTarget(defendingTeam);
            if (target == null) continue;

            if (canHit()) {
                int damage = attacker.performAttack();
                String damageLog = String.format("💥 %s атакує %s і завдає ", attacker.getName(), target.getName());
                System.out.print(damageLog);
                logger.log(damageLog);

                target.takeDamage(damage);

                String resultLog = String.format(ConsoleColors.RED + "%d шкоди" + ConsoleColors.RESET + ". У %s залишилось %d HP.",
                        damage, target.getName(), target.getHealth());
                System.out.println(resultLog);
                logger.log(String.format("%d шкоди. У %s залишилось %d HP.", damage, target.getName(), target.getHealth()));

            } else {
                String logEntry = String.format(ConsoleColors.GRAY + "💨 %s промахнувся по %s!"+ ConsoleColors.RESET, attacker.getName(), target.getName());
                System.out.println(logEntry);
                logger.log(String.format("💨 %s промахнувся по %s!", attacker.getName(), target.getName()));
            }
            try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }

    private Droid getRandomAliveTarget(List<Droid> team) {
        List<Droid> aliveDroids = team.stream().filter(Droid::isAlive).toList();
        if (aliveDroids.isEmpty()) {
            return null;
        }
        return aliveDroids.get(random.nextInt(aliveDroids.size()));
    }
    private boolean isTeamAlive(List<Droid> team) {
        return team.stream().anyMatch(Droid::isAlive);
    }
    private String getTeamNames(List<Droid> team) {
        StringBuilder names = new StringBuilder();
        for (int i = 0; i < team.size(); i++) {
            names.append(team.get(i).getName());
            if (i < team.size() - 1) {
                names.append(", ");
            }
        }
        return names.toString();
    }
    public void replayLastBattle() {
        logger.replay();
    }
}