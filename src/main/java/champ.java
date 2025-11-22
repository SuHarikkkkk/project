package main.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class champ {

    public class Player {
        private String name;
        private String team;
        private String city;
        private String position;
        private String agency;
        private double price;
        private int matches;
        private int goals;
        private int assists;
        private int yellow;
        private int red;

        public Player(String name, String team, String city, String position,
                      String agency, double price, int matches, int goals,
                      int assists, int yellow, int red) {
            this.name = name;
            this.team = team;
            this.city = city;
            this.position = position;
            this.agency = agency;
            this.price = price;
            this.matches = matches;
            this.goals = goals;
            this.assists = assists;
            this.yellow = yellow;
            this.red = red;
        }


        public String getName() { return name; }
        public String getTeam() { return team; }
        public String getCity() { return city; }
        public String getPosition() { return position; }
        public String getAgency() { return agency; }
        public double getPrice() { return price; }
        public int getMatches() { return matches; }
        public int getGoals() { return goals; }
        public int getAssists() { return assists; }
        public int getYellow() { return yellow; }
        public int getRed() { return red; }
    }

    public List<Player> readPlayers(String filename) throws IOException {
        List<Player> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            br.readLine();

            list = br.lines()
                    .map(line -> line.split(";"))
                    .map(a -> new Player(
                            a[0],
                            a[1],
                            a[2],
                            a[3],
                            a[5],
                            Double.parseDouble(a[6]),
                            Integer.parseInt(a[7]),
                            Integer.parseInt(a[8]),
                            Integer.parseInt(a[9]),
                            Integer.parseInt(a[10]),
                            Integer.parseInt(a[11])
                    ))

                    .collect(Collectors.toList());
        }

        return list;
    }
    public interface IResolver {
        long countPlayersWithoutAgency();
        int maxGoalsByDefender();
        String positionOfMostExpensiveGerman();
        Map<String, List<String>> namesByPosition();
        Set<String> allTeams();
        Map<String, Integer> top5TeamsByGoals();
        String cheapestAgency();
        String teamWithMostAvgRedCards();
    }
    public class Resolver implements IResolver {

        private final List<Player> players;

        public Resolver(List<Player> players) {
            this.players = players;
        }

        @Override
        public long countPlayersWithoutAgency() {
            return players.stream()
                    .filter(p -> p.getAgency() == null || p.getAgency().isEmpty())
                    .count();
        }

        @Override
        public int maxGoalsByDefender() {
            return players.stream()
                    .filter(p -> p.getPosition().equalsIgnoreCase("защитник"))
                    .mapToInt(Player::getGoals)
                    .max()
                    .orElse(0);
        }

        @Override
        public String positionOfMostExpensiveGerman() {
            return players.stream()
                    .filter(p -> p.getCity().equalsIgnoreCase("√ермани€"))
                    .max(Comparator.comparingDouble(Player::getPrice))
                    .map(Player::getPosition)
                    .orElse("нет данных");
        }

        @Override
        public Map<String, List<String>> namesByPosition() {
            return players.stream()
                    .collect(Collectors.groupingBy(
                            Player::getPosition,
                            Collectors.mapping(Player::getName, Collectors.toList())
                    ));
        }

        @Override
        public Set<String> allTeams() {
            return players.stream()
                    .map(Player::getTeam)
                    .collect(Collectors.toSet());
        }

        @Override
        public Map<String, Integer> top5TeamsByGoals() {
            return players.stream()
                    .collect(Collectors.groupingBy(
                            Player::getTeam,
                            Collectors.summingInt(Player::getGoals)
                    ))
                    .entrySet().stream()
                    .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
                    .limit(5)
                    .collect(Collectors.toMap(
                            Map.Entry::getKey,
                            Map.Entry::getValue,
                            (a,b)->a,
                            LinkedHashMap::new
                    ));
        }

        @Override
        public String cheapestAgency() {
            return players.stream()
                    .filter(p -> p.getAgency() != null && !p.getAgency().isEmpty())
                    .collect(Collectors.groupingBy(
                            Player::getAgency,
                            Collectors.summingDouble(Player::getPrice)
                    ))
                    .entrySet().stream()
                    .min(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("нет данных");
        }

        @Override
        public String teamWithMostAvgRedCards() {
            return players.stream()
                    .collect(Collectors.groupingBy(
                            Player::getTeam,
                            Collectors.averagingInt(Player::getRed)
                    ))
                    .entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("нет данных");
        }
    }
}

