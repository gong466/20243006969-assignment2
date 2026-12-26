package com.example.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Holds all of the Whack-a-Mole game logic: the mole spawn loop,
 * the 30 second countdown and the scoring.
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;   // how long a mole stays up (ms)
    private static final long GAME_DURATION = 30000;      // total game length (ms)

    private int currentScore = 0;
    private int timeRemaining = 30;
    private int currentMoleIndex = -1;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;

    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;

    private boolean isGameRunning = false;
    private Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.random = new Random();

        // Wrap each of the nine ImageViews in a Mole object
        moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }

        // Tap handling for every hole
        for (int i = 0; i < moleViews.size(); i++) {
            final int index = i;
            moleViews.get(i).setOnClickListener(v -> onMoleTapped(index));
        }
    }

    /** Resets the score and starts both the countdown and the mole loop. */
    public void startGame() {
        isGameRunning = true;
        currentScore = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }
    /** Stops the countdown and the mole loop. Called when the game screen closes. */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }

    /** 30 second countdown timer that ticks once per second. */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                isGameRunning = false;
                stopMoleLoop();
                hideMole();
                timerTextView.setText("Timer: 0");

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("finalScore", currentScore);
                context.startActivity(intent);
            }
        }.start();
    }

    /** Schedules the mole to jump to a new random hole every MOLE_DISPLAY_TIME. */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    private void showMole(int index) {
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        currentMoleIndex = index;
    }

    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            Mole mole = moles.get(currentMoleIndex);
            mole.setVisible(false);
            mole.getImageView().setImageResource(R.drawable.img_without_mole);
        }
        currentMoleIndex = -1;
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }

    /** Called when the player taps one of the nine holes. */
    private void onMoleTapped(int index) {
        if (!isGameRunning) {
            return;
        }
        if (moles.get(index).isVisible()) {
            currentScore++;
            updateScoreText();
            hideMole();
        }
    }
}