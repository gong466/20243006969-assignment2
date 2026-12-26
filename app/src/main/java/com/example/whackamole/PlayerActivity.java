package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/** Lets the player enter a name and pick an avatar colour after a game. */
public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avator);   // id in the layout is spelled "rg_avator"

        finalScore = getIntent().getIntExtra("finalScore", 0);
        tv_playerscore.setText("Score: " + finalScore);

        leaderboardInstance = Leaderboard.getInstance();
    }

    /** Called by the "Submit" button (android:onClick). */
    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable avatar = resolveAvatar(rg_avatar.getCheckedRadioButtonId());
        leaderboardInstance.updateLeaderboard(new Player(name, avatar, finalScore));

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /** Maps the selected RadioButton to the matching mole image. */
    private Drawable resolveAvatar(int checkedId) {
        int resId;
        if (checkedId == R.id.rb_blue) {
            resId = R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            resId = R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            resId = R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            resId = R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            resId = R.drawable.img_pink_mole;
        } else {
            resId = R.drawable.img_grey_mole;
        }
        return getDrawable(resId);
    }
}