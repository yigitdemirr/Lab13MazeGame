package com.example.lab12maze;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

/*
 * Student: Yiğit Demir
 * Student ID: 56442
 * Lab 12 - Maze Game Core Logic
 */

public class GameActivity extends Activity {

    private static final int LEFT = 1;
    private static final int RIGHT = 2;
    private static final int UP = 4;
    private static final int DOWN = 8;
    private static final int START = 16;

    /*
     * Maze rules:
     * 1 = left
     * 2 = right
     * 4 = up
     * 8 = down
     * 16 = start marker, not a movement direction
     * 0 = end room
     *
     * Start room is value 28 at row 1, column 0.
     * 28 = 16 + 8 + 4, so it is the start room and has UP/DOWN exits.
     */
    private final int[][] maze = {
            {10,  8, 10,  9},
            {28,  1,  0, 12},
            {12, 10,  9, 13},
            { 6,  5,  6,  5}
    };

    private int currentRow = 0;
    private int currentCol = 0;

    private TextView roomInfoText;
    private TextView valueText;

    private Button leftButton;
    private Button rightButton;
    private Button upButton;
    private Button downButton;

    private final int availableColor = Color.rgb(76, 175, 80);
    private final int unavailableColor = Color.rgb(158, 158, 158);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        roomInfoText = findViewById(R.id.roomInfoText);
        valueText = findViewById(R.id.valueText);

        leftButton = findViewById(R.id.leftButton);
        rightButton = findViewById(R.id.rightButton);
        upButton = findViewById(R.id.upButton);
        downButton = findViewById(R.id.downButton);

        if (savedInstanceState != null) {
            currentRow = savedInstanceState.getInt("row");
            currentCol = savedInstanceState.getInt("col");
        } else {
            findStartRoom();
        }

        leftButton.setOnClickListener(v -> move(0, -1, LEFT));
        rightButton.setOnClickListener(v -> move(0, 1, RIGHT));
        upButton.setOnClickListener(v -> move(-1, 0, UP));
        downButton.setOnClickListener(v -> move(1, 0, DOWN));

        updateUI();
    }

    private void findStartRoom() {
        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[row].length; col++) {
                if ((maze[row][col] & START) != 0) {
                    currentRow = row;
                    currentCol = col;
                    return;
                }
            }
        }

        currentRow = 0;
        currentCol = 0;
    }

    private void move(int rowChange, int colChange, int directionBit) {
        if (!canMove(directionBit, rowChange, colChange)) {
            Toast.makeText(this, "You cannot move in this direction.", Toast.LENGTH_SHORT).show();
            return;
        }

        currentRow += rowChange;
        currentCol += colChange;

        if (maze[currentRow][currentCol] == 0) {
            Intent intent = new Intent(GameActivity.this, ResultActivity.class);
            intent.putExtra("row", currentRow);
            intent.putExtra("col", currentCol);
            startActivity(intent);
            finish();
            return;
        }

        updateUI();
    }

    private boolean canMove(int directionBit, int rowChange, int colChange) {
        int currentRoomValue = maze[currentRow][currentCol];

        // Ignore start marker bit 16. Only bits 1, 2, 4, 8 are movement directions.
        int movementBits = currentRoomValue & 15;

        boolean hasDoor = (movementBits & directionBit) != 0;

        int nextRow = currentRow + rowChange;
        int nextCol = currentCol + colChange;

        boolean insideMaze =
                nextRow >= 0 &&
                        nextRow < maze.length &&
                        nextCol >= 0 &&
                        nextCol < maze[0].length;

        return hasDoor && insideMaze;
    }

    private void updateUI() {
        int roomValue = maze[currentRow][currentCol];

        roomInfoText.setText("Current room: row " + currentRow + ", column " + currentCol);
        valueText.setText("Room value: " + roomValue);

        updateButton(leftButton, canMove(LEFT, 0, -1));
        updateButton(rightButton, canMove(RIGHT, 0, 1));
        updateButton(upButton, canMove(UP, -1, 0));
        updateButton(downButton, canMove(DOWN, 1, 0));
    }

    private void updateButton(Button button, boolean available) {
        button.setEnabled(available);

        if (available) {
            button.setBackgroundTintList(ColorStateList.valueOf(availableColor));
            button.setTextColor(Color.WHITE);
        } else {
            button.setBackgroundTintList(ColorStateList.valueOf(unavailableColor));
            button.setTextColor(Color.DKGRAY);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("row", currentRow);
        outState.putInt("col", currentCol);
        super.onSaveInstanceState(outState);
    }
}