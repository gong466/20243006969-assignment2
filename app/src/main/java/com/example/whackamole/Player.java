package com.example.whackamole;

import android.graphics.drawable.Drawable;

/** Represents a player: name, avatar image and score. */
public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}