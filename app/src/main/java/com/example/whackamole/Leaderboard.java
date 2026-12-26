package com.example.whackamole;

import java.util.ArrayList;

/** Singleton holding the top five scores, kept in descending order. */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /** Adds a player, sorts by score and trims the list to five entries. */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        leaderboard.sort((a, b) -> Integer.compare(b.getPlayerScore(), a.getPlayerScore()));
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}