package com.ims.set5;

public class MazeGame {
    public static final int LEFT = 1;
    public static final int RIGHT = 2;
    public static final int UP = 4;
    public static final int DOWN = 8;
    public static final int START = 16;

    private final int[][] maze = {
            {10,  8, 10,  9},
            {28,  1,  0, 12},
            {12, 10,  9, 13},
            { 6,  5,  6,  5}
    };

    private int row;
    private int col;

    public MazeGame() {
        findStartRoom();
    }

    private void findStartRoom() {
        for (int r = 0; r < maze.length; r++) {
            for (int c = 0; c < maze[r].length; c++) {
                if ((maze[r][c] & START) != 0) {
                    row = r;
                    col = c;
                    return;
                }
            }
        }

        row = 0;
        col = 0;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getCurrentRoomValue() {
        return maze[row][col];
    }

    public boolean isFinished() {
        return maze[row][col] == 0;
    }

    public boolean canMoveLeft() {
        return canMove(LEFT, row, col - 1);
    }

    public boolean canMoveRight() {
        return canMove(RIGHT, row, col + 1);
    }

    public boolean canMoveUp() {
        return canMove(UP, row - 1, col);
    }

    public boolean canMoveDown() {
        return canMove(DOWN, row + 1, col);
    }

    private boolean canMove(int directionBit, int targetRow, int targetCol) {
        if (!isInsideMaze(targetRow, targetCol)) {
            return false;
        }

        int movementBitsOnly = maze[row][col] & 15;

        return (movementBitsOnly & directionBit) != 0;
    }

    private boolean isInsideMaze(int targetRow, int targetCol) {
        return targetRow >= 0
                && targetRow < maze.length
                && targetCol >= 0
                && targetCol < maze[targetRow].length;
    }

    public boolean moveLeft() {
        if (!canMoveLeft()) {
            return false;
        }

        col--;
        return true;
    }

    public boolean moveRight() {
        if (!canMoveRight()) {
            return false;
        }

        col++;
        return true;
    }

    public boolean moveUp() {
        if (!canMoveUp()) {
            return false;
        }

        row--;
        return true;
    }

    public boolean moveDown() {
        if (!canMoveDown()) {
            return false;
        }

        row++;
        return true;
    }

    public void setPosition(int row, int col) {
        if (isInsideMaze(row, col)) {
            this.row = row;
            this.col = col;
        }
    }
}
