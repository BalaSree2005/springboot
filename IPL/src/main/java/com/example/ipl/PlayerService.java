package com.example.ipl;

import java.util.*;

public class PlayerService {
    private Player player;
    private Map<Integer, Player> playerDatabase = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void addPlayer(Player p) {
        playerDatabase.put(p.getId(), p);
    }

    public void updatePlayer(Player p) {
        playerDatabase.put(p.getId(), p);
    }

    public void deletePlayer(int id) {
        playerDatabase.remove(id);
    }

    public Player getPlayerById(int id) {
        return playerDatabase.get(id);
    }

    public List<Player> getPlayersByTeam(String team) {
        List<Player> teamPlayers = new ArrayList<>();
        for (Player p : playerDatabase.values()) {
            if (p.getTeam().equalsIgnoreCase(team)) {
                teamPlayers.add(p);
            }
        }
        return teamPlayers;
    }

    public Player getTopScorer() {
        return playerDatabase.values().stream()
                .max(Comparator.comparingInt(Player::getRuns))
                .orElse(null);
    }

    public Player getTopWicketTaker() {
        return playerDatabase.values().stream()
                .max(Comparator.comparingInt(Player::getWickets))
                .orElse(null);
    }

    public void displayAllPlayers() {
        System.out.println("\n--- Player List ---");
        for (Player p : playerDatabase.values()) {
            System.out.println(p);
        }
    }

    // Console-based menu
    public void runMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- IPL Player Management ---");
            System.out.println("1. Add Player");
            System.out.println("2. Update Player");
            System.out.println("3. Delete Player");
            System.out.println("4. Get Player by ID");
            System.out.println("5. Display All Players");
            System.out.println("6. Get Players by Team");
            System.out.println("7. Get Top Scorer");
            System.out.println("8. Get Top Wicket-Taker");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1: addPlayerFromInput(); break;
                case 2: updatePlayerFromInput(); break;
                case 3: deletePlayerFromInput(); break;
                case 4: getPlayerById(); break;
                case 5: displayAllPlayers(); break;
                case 6: getPlayersByTeam(); break;
                case 7:
                    System.out.println("Top Scorer: " + getTopScorer());
                    break;
                case 8:
                    System.out.println("Top Wicket-Taker: " + getTopWicketTaker());
                    break;
                case 9: exit = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void addPlayerFromInput() {
        System.out.print("Enter ID: "); int id = scanner.nextInt();
        System.out.print("Enter Name: "); String name = scanner.next();
        System.out.print("Enter Team: "); String team = scanner.next();
        System.out.print("Enter Role: "); String role = scanner.next();
        System.out.print("Enter Runs: "); int runs = scanner.nextInt();
        System.out.print("Enter Wickets: "); int wickets = scanner.nextInt();

        Player p = new Player();
        p.setId(id); p.setName(name); p.setTeam(team);
        p.setRole(role); p.setRuns(runs); p.setWickets(wickets);

        addPlayer(p);
        System.out.println("Player added.");
    }

    private void updatePlayerFromInput() {
        System.out.print("Enter Player ID to update: ");
        int id = scanner.nextInt();
        Player existing = getPlayerById(id);
        if (existing != null) {
            System.out.print("Enter New Name: "); String name = scanner.next();
            System.out.print("Enter New Team: "); String team = scanner.next();
            System.out.print("Enter New Role: "); String role = scanner.next();
            System.out.print("Enter New Runs: "); int runs = scanner.nextInt();
            System.out.print("Enter New Wickets: "); int wickets = scanner.nextInt();

            existing.setName(name); existing.setTeam(team); existing.setRole(role);
            existing.setRuns(runs); existing.setWickets(wickets);

            updatePlayer(existing);
            System.out.println("Player updated.");
        } else {
            System.out.println("Player not found.");
        }
    }

    private void deletePlayerFromInput() {
        System.out.print("Enter Player ID to delete: ");
        int id = scanner.nextInt();
        if (getPlayerById(id) != null) {
            deletePlayer(id);
            System.out.println("Player deleted.");
        } else {
            System.out.println("Player not found.");
        }
    }

    private void getPlayerById() {
        System.out.print("Enter Player ID: ");
        int id = scanner.nextInt();
        Player p = getPlayerById(id);
        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Player not found.");
        }
    }

    private void getPlayersByTeam() {
        System.out.print("Enter Team Name: ");
        String team = scanner.next();
        List<Player> teamPlayers = getPlayersByTeam(team);
        if (!teamPlayers.isEmpty()) {
            System.out.println("Players in " + team + ":");
            for (Player p : teamPlayers) {
                System.out.println(p);
            }
        } else {
            System.out.println("No players found for team " + team);
        }
    }
}
