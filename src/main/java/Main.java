package main.java;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {

        /*champ c = new champ();

        String file = "src/main/resources/fakePlayers.csv";

        List<champ.Player> players = c.readPlayers(file);

        champ.Resolver resolver = c.new Resolver(players);

        System.out.println("===== РЕЗУЛЬТАТЫ ЗАДАНИЯ 1 =====");

        System.out.println("1. Игроков без агентства: "
                + resolver.countPlayersWithoutAgency());

        System.out.println("2. Макс. голов у защитника: "
                + resolver.maxGoalsByDefender());

        System.out.println("3. Позиция самого дорогого немца: "
                + resolver.positionOfMostExpensiveGerman());

        System.out.println("4. Игроки по позициям:");
        resolver.namesByPosition().forEach((pos, names) ->
                System.out.println("   " + pos + ": " + names));

        System.out.println("5. Команды: " + resolver.allTeams());

        System.out.println("6. Топ-5 команд по голам: "
                + resolver.top5TeamsByGoals());

        System.out.println("7. Агентство с минимальной суммой игроков: "
                + resolver.cheapestAgency());

        System.out.println("8. Команда с самым высоким средним числом красных: "
                + resolver.teamWithMostAvgRedCards());

        System.out.println("================================");*/

        champ c = new champ();

        List<champ.Player> players = c.readPlayers("src/main/resources/fakePlayers.csv");

        Map<String, Double> totals = players.stream()
                .collect(Collectors.groupingBy(
                        champ.Player::getTeam,
                        Collectors.summingDouble(champ.Player::getPrice)
                ));

        Map<String, Double> top10 = totals.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(10)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));

        ChartBuilder.showTopTeamsBarChart(top10);

        System.out.println("График построен.");

    }

}
