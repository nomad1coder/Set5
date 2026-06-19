package com.ims.set5;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {
    private MazeGame mazeGame;

    private TextView roomInfo;
    private Button btnLeft;
    private Button btnRight;
    private Button btnUp;
    private Button btnDown;

    private static final int AVAILABLE_COLOR = Color.rgb(76, 175, 80);
    private static final int UNAVAILABLE_COLOR = Color.rgb(120, 120, 120);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        mazeGame = new MazeGame();

        if (savedInstanceState != null) {
            int row = savedInstanceState.getInt("row", mazeGame.getRow());
            int col = savedInstanceState.getInt("col", mazeGame.getCol());
            mazeGame.setPosition(row, col);
        }

        roomInfo = findViewById(R.id.roomInfo);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnUp = findViewById(R.id.btnUp);
        btnDown = findViewById(R.id.btnDown);

        btnLeft.setOnClickListener(v -> attemptMove("left"));
        btnRight.setOnClickListener(v -> attemptMove("right"));
        btnUp.setOnClickListener(v -> attemptMove("up"));
        btnDown.setOnClickListener(v -> attemptMove("down"));

        updateRoomScreen();
    }

    private void attemptMove(String direction) {
        boolean moved = false;

        switch (direction) {
            case "left":
                moved = mazeGame.moveLeft();
                break;

            case "right":
                moved = mazeGame.moveRight();
                break;

            case "up":
                moved = mazeGame.moveUp();
                break;

            case "down":
                moved = mazeGame.moveDown();
                break;
        }

        if (!moved) {
            Toast.makeText(this, "Invalid move blocked", Toast.LENGTH_SHORT).show();
            updateRoomScreen();
            return;
        }

        if (mazeGame.isFinished()) {
            Intent intent = new Intent(GameActivity.this, ResultActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        updateRoomScreen();
    }

    private void updateRoomScreen() {
        String text = "Room coordinates\n"
                + "Row: " + mazeGame.getRow()
                + " | Column: " + mazeGame.getCol()
                + "\nRoom value: " + mazeGame.getCurrentRoomValue();

        roomInfo.setText(text);

        updateButton(btnLeft, mazeGame.canMoveLeft());
        updateButton(btnRight, mazeGame.canMoveRight());
        updateButton(btnUp, mazeGame.canMoveUp());
        updateButton(btnDown, mazeGame.canMoveDown());
    }

    private void updateButton(Button button, boolean available) {
        button.setEnabled(available);

        if (available) {
            button.setBackgroundColor(AVAILABLE_COLOR);
            button.setTextColor(Color.WHITE);
        } else {
            button.setBackgroundColor(UNAVAILABLE_COLOR);
            button.setTextColor(Color.WHITE);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("row", mazeGame.getRow());
        outState.putInt("col", mazeGame.getCol());
        super.onSaveInstanceState(outState);
    }
}
