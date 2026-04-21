package com.example.localservicefinderapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class RewardActivity extends AppCompatActivity {

    private TextView tvTimer, tvScore;
    private ImageView ivCoin;
    private Button btnStartGame;
    private int score = 0;
    private boolean isGameRunning = false;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reward);

        tvTimer = findViewById(R.id.tvTimer);
        tvScore = findViewById(R.id.tvScore);
        ivCoin = findViewById(R.id.ivCoin);
        btnStartGame = findViewById(R.id.btnStartGame);

        ivCoin.setVisibility(View.GONE);

        btnStartGame.setOnClickListener(v -> startGame());

        ivCoin.setOnClickListener(v -> {
            if (isGameRunning) {
                score++;
                tvScore.setText("Coins: " + score);
                moveCoin();
            }
        });
    }

    private void startGame() {
        score = 0;
        tvScore.setText("Coins: 0");
        btnStartGame.setVisibility(View.GONE);
        ivCoin.setVisibility(View.VISIBLE);
        isGameRunning = true;
        moveCoin();

        new CountDownTimer(5000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                tvTimer.setText("Time: " + (millisUntilFinished / 1000) + "s");
            }

            @Override
            public void onFinish() {
                isGameRunning = false;
                ivCoin.setVisibility(View.GONE);
                tvTimer.setText("Game Over!");
                
                // Return result to calling activity
                Intent resultIntent = new Intent();
                resultIntent.putExtra("points", score * 10); // Each tap worth 10 coins
                setResult(RESULT_OK, resultIntent);
                
                // Close after a short delay so user can see score
                ivCoin.postDelayed(() -> finish(), 2000);
            }
        }.start();
    }

    private void moveCoin() {
        View root = findViewById(android.R.id.content);
        int maxWidth = root.getWidth() - ivCoin.getWidth();
        int maxHeight = root.getHeight() - ivCoin.getHeight() - 200; // Leave space for score

        if (maxWidth > 0 && maxHeight > 0) {
            ivCoin.setX(random.nextInt(maxWidth));
            ivCoin.setY(random.nextInt(maxHeight) + 100);
        }
    }
}
