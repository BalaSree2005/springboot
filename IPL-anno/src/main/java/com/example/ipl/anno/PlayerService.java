package com.example.ipl.anno;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PlayerService {

    @Autowired
    private Player player;

    private Map<Integer, Player> playerDatabase = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void runMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- IPL Player Management ---");
            System.out.println("1. Add Player");
            System.out.println("2. Update Player");
            System.out.println("3. Delete Player");
            System.out.println("4. Get Player by ID");
            System.out.println("5. Display All Players");
            System.out.println("6. Top Scorer");
            System.out.println("7. Top Wicket-Taker");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> addPlayerFromInput();
                case 2 -> updatePlayerFromInput();
                case 3 -> deletePlayerFromInput();
                case 4 -> getPlayerById();
                case 5 -> displayAllPlayers();
                case 6 -> displayTopScorer();
                case 7 -> displayTopWicketTaker();
                case 8 -> exit = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addPlayerFromInput() {
        Player p = new Player();
        System.out.print("Enter ID: "); p.setId(scanner.nextInt());
        System.out.print("Name: "); p.setName(scanner.next());
        System.out.print("Team: "); p.setTeam(scanner.next());
        System.out.print("Role: "); p.setRole(scanner.next());
        System.out.print("Runs: "); p.setRuns(scanner.nextInt());
        System.out.print("Wickets: "); p.setWickets(scanner.nextInt());

        playerDatabase.put(p.getId(), p);
        System.out.println("Player added.");
    }

    private void updatePlayerFromInput() {
        System.out.print("Enter ID to update: ");
        int id = scanner.nextInt();
        if (playerDatabase.containsKey(id)) {
            Player p = playerDatabase.get(id);
            System.out.print("Updated Name: "); p.setName(scanner.next());
            System.out.print("Team: "); p.setTeam(scanner.next());
            System.out.print("Role: "); p.setRole(scanner.next());
            System.out.print("Runs: "); p.setRuns(scanner.nextInt());
            System.out.print("Wickets: "); p.setWickets(scanner.nextInt());
            System.out.println("Player updated.");
        } else {
            System.out.println("Player not found.");
        }
    }

    private void deletePlayerFromInput() {
        System.out.print("Enter ID to delete: ");
        int id = scanner.nextInt();
        if (playerDatabase.remove(id) != null) {
            System.out.println("Player deleted.");
        } else {
            System.out.println("Player not found.");
        }
    }

    private void getPlayerById() {
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        Player p = playerDatabase.get(id);
        System.out.println(p != null ? p : "Player not found.");
    }

    private void displayAllPlayers() {
        if (playerDatabase.isEmpty()) {
            System.out.println("No players found.");
            return;
        }
        playerDatabase.values().forEach(System.out::println);
    }

    private void displayTopScorer() {
        Player top = playerDatabase.values().stream()
                .max(Comparator.comparingInt(Player::getRuns)).orElse(null);
        System.out.println(top != null ? "Top Scorer:\n" + top : "No players.");
    }

    private void displayTopWicketTaker() {
        Player top = playerDatabase.values().stream()
                .max(Comparator.comparingInt(Player::getWickets)).orElse(null);
        System.out.println(top != null ? "Top Wicket-Taker:\n" + top : "No players.");
    }
}
