package com.example.lab12maze;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

/*
 * Student: Yiğit Demir
 * Student ID: 56442
 * Lab 12 - Maze Game Core Logic
 */

public class MainActivity extends Activity {

    private Button startButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        startButton = findViewById(R.id.startButton);

        startButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GameActivity.class);
            intent.putExtra("newGame", true);
            startActivity(intent);
        });
    }
}