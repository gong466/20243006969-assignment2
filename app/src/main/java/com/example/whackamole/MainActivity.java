package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/** Home screen with the Play Game and Leaderboard buttons. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /** Called by the "Play Game" button (android:onClick). */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /** Called by the "Leaderboard" button (android:onClick). */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}