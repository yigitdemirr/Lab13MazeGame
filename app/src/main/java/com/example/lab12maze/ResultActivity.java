package com.example.lab12maze;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

/*
 * Student: Yiğit Demir
 * Student ID: 56442
 * Lab 12 - Maze Game Core Logic
 */

public class ResultActivity extends Activity {

    private TextView resultText;
    private Button playAgainButton;
    private Button backToMenuButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resultText = findViewById(R.id.resultText);
        playAgainButton = findViewById(R.id.playAgainButton);
        backToMenuButton = findViewById(R.id.backToMenuButton);

        int row = getIntent().getIntExtra("row", -1);
        int col = getIntent().getIntExtra("col", -1);

        resultText.setText("You win!\nFinished at room: row " + row + ", column " + col);

        playAgainButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, GameActivity.class);
            intent.putExtra("newGame", true);
            startActivity(intent);
            finish();
        });

        backToMenuButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}