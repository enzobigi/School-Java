// This is the main processing library, but there are others that can be imported.

import processing.core.PApplet;

public class Tetris extends PApplet {
    // Leave this method as is. It's just there to get the program to run correctly.
    public static void main(String[] args) {
        PApplet.main("Tetris", args);
    }

    // **** ALL YOUR CODE SHOULD GO BELOW THIS COMMENT ****

    // GLOBAL VARIABLES GO HERE!
    int COLS = 10;
    int ROWS = 20;
    int CELL = 30;
    int[][] board = new int[ROWS][COLS];

    boolean gameOver = false;

    // Play Again button position and size
    int buttonX = 75;
    int buttonY = 320;
    int buttonW = 150;
    int buttonH = 50;

    boolean testMode = false;

    // 7 pieces
    int[][][] SHAPES = {
            // Line
            {{0, 1, 0, 0},
                    {0, 1, 0, 0},
                    {0, 1, 0, 0},
                    {0, 1, 0, 0}
            },
            // Square
            {{1, 1, 0, 0},
                    {1, 1, 0, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            },
            // T
            {{0, 1, 0, 0},
                    {1, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            },
            // L
            {{1, 0, 0, 0},
                    {1, 0, 0, 0},
                    {1, 1, 0, 0},
                    {0, 0, 0, 0}
            },
            // J (opposite L)
            {{0, 1, 0, 0},
                    {0, 1, 0, 0},
                    {1, 1, 0, 0},
                    {0, 0, 0, 0}
            },
            // S
            {{0, 1, 1, 0},
                    {1, 1, 0, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            },
            // Z (opposite S)
            {{1, 1, 0, 0},
                    {0, 1, 1, 0},
                    {0, 0, 0, 0},
                    {0, 0, 0, 0}
            }
    };

    int[][] currentpiece;
    int pieceX = 3;
    int pieceY = 0;
    int lastDrop = 0;
    int dropInterval = 500;
    int score = 0;
    int linesCleared = 0;

    // This method only runs once before the draw() loop begins. Always set the size() of the canvas here.
    public void settings() {
        size(600, 600);
    }

    // Runs only once. Useful for any other "setup" code you need before the draw() loop begins.
    public void setup() {
        spawnnewpiece();
    }

    // Picks a random piece and puts it at the top
    public void spawnnewpiece() {
        int r = (int) random(7);
        currentpiece = SHAPES[r];
        pieceX = 3;
        pieceY = 0;

        // NEW: if the new piece doesn't fit, the stack has reached the top
        if (!canPlace(currentpiece, pieceX, pieceY)) {
            gameOver = true;
        }
    }

    // The draw() method runs continuously in a loop.
    public void draw() {
        background(20);

        // Only drop pieces while the game is running
        if (!gameOver && !testMode) {
            if (millis() - lastDrop > dropInterval) {
                if (canPlace(currentpiece, pieceX, pieceY + 1)) {
                    pieceY++;
                } else {
                    lockPiece();
                    clearLines();
                    spawnnewpiece();
                }
                lastDrop = millis();
            }
        }

        drawBoard();
        drawPiece();
        drawScore();

        // NEW: draw the game-over screen on top of everything
        if (gameOver) {
            drawGameOver();
        }
    }

    // Draws every cell of the board
    void drawBoard() {
        stroke(50);
        strokeWeight(1);
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (board[row][col] == 0) {
                    fill(0);
                } else {
                    fill(0, 200, 255);
                }
                rect(col * CELL, row * CELL, CELL, CELL);
            }
        }
    }

    // Draws the falling piece
    void drawPiece() {
        fill(255, 150, 0);
        stroke(0);
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (currentpiece[row][col] == 1) {
                    rect((pieceX + col) * CELL, (pieceY + row) * CELL, CELL, CELL);
                }
            }
        }
    }

    // True if the shape fits at (x, y): not off the board and not on top of other blocks
    boolean canPlace(int[][] shape, int x, int y) {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (shape[row][col] == 0) continue;

                int boardX = x + col;
                int boardY = y + row;

                if (boardX < 0 || boardX >= COLS || boardY >= ROWS) return false;
                if (boardY >= 0 && board[boardY][boardX] != 0) return false;
            }
        }
        return true;
    }

    // Arrow keys move the piece, but only if it fits in the new spot
    // Arrow keys move the piece, but only if it fits in the new spot
    public void keyPressed() {
        if (gameOver) return;

        // T turns test mode on/off
        if (key == 't' || key == 'T') {
            testMode = !testMode;
            return;
        }

        if (key == CODED) {
            if (keyCode == LEFT && canPlace(currentpiece, pieceX - 1, pieceY)) {
                pieceX -= 1;
            } else if (keyCode == RIGHT && canPlace(currentpiece, pieceX + 1, pieceY)) {
                pieceX += 1;
            } else if (keyCode == DOWN && canPlace(currentpiece, pieceX, pieceY + 1)) {
                pieceY += 1;
            }
        }
    }

    // Processing calls this when the mouse is clicked
    public void mousePressed() {
        // Game over: the click only matters if it's on the Play Again button
        if (gameOver) {
            if (mouseX > buttonX && mouseX < buttonX + buttonW
                    && mouseY > buttonY && mouseY < buttonY + buttonH) {
                resetGame();
            }
            return;   // stop here, so test mode doesn't also react to this click
        }

        // Test mode: click a cell to toggle a block on or off
        if (testMode) {
            int col = mouseX / CELL;
            int row = mouseY / CELL;

            // Only on the board (clicking the score area would crash otherwise)
            if (row < ROWS && col < COLS) {
                if (board[row][col] == 0) {
                    board[row][col] = 1;
                } else {
                    board[row][col] = 0;
                }
            }
        }
    }

    // Copies the falling piece's blocks into the board so they stay there
    void lockPiece() {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (currentpiece[row][col] == 1) {
                    int boardX = pieceX + col;
                    int boardY = pieceY + row;
                    board[boardY][boardX] = 1;
                }
            }
        }
    }
    // Finds full rows, deletes them, moves everything above down, and adds to the score
    void clearLines() {
        int cleared = 0;   // how many rows this piece cleared

        // Go from the bottom row up
        for (int row = ROWS - 1; row >= 0; row--) {

            // Checks if the row is full
            boolean full = true;
            for (int col = 0; col < COLS; col++) {
                if (board[row][col] == 0) {
                    full = false;
                    break;   // found an empty cell, no need to keep checking
                }
            }

            if (full) {
                // Copy every row above this one down by one
                for (int r = row; r > 0; r--) {
                    for (int col = 0; col < COLS; col++) {
                        board[r][col] = board[r - 1][col];
                    }
                }
                // The top row is now empty
                for (int col = 0; col < COLS; col++) {
                    board[0][col] = 0;
                }

                cleared++;
                row++;   // check this same row again, because a new row just moved into it
            }
        }

        // Clearing more rows at once is worth more points
        if (cleared == 1) score += 100;
        if (cleared == 2) score += 300;
        if (cleared == 3) score += 500;
        if (cleared == 4) score += 800;   // a "Tetris"!

        linesCleared += cleared;
    }

    // Draws the score on the right side of the screen
    void drawScore() {
        fill(255);
        textSize(24);
        text("SCORE", 340, 50);
        text(score, 340, 85);
        text("LINES", 340, 140);
        text(linesCleared, 340, 175);

        if (testMode) {
            fill(255, 200, 0);
            text("TEST MODE", 340, 250);
        }
    }
    // Darkens the board and shows "GAME OVER" with a Play Again button
    void drawGameOver() {
        // See-through black layer over the board (the 4th number is transparency)
        noStroke();
        fill(0, 0, 0, 180);
        rect(0, 0, COLS * CELL, ROWS * CELL);

        // "GAME OVER" text
        textAlign(CENTER);
        fill(255, 60, 60);
        textSize(36);
        text("GAME OVER", COLS * CELL / 2, 260);

        // The button changes color when the mouse is over it
        boolean hovering = mouseX > buttonX && mouseX < buttonX + buttonW
                && mouseY > buttonY && mouseY < buttonY + buttonH;
        if (hovering) {
            fill(255, 240, 150);
        } else {
            fill(255);
        }
        stroke(0);
        strokeWeight(2);
        rect(buttonX, buttonY, buttonW, buttonH, 10);   // the 10 rounds the corners

        fill(0);
        textSize(20);
        text("Play Again", buttonX + buttonW / 2, buttonY + 32);

        textAlign(LEFT);   // put this back so the score text isn't affected
    }


    // Clears everything and starts a new game
    void resetGame() {
        board = new int[ROWS][COLS];   // empty board
        score = 0;
        linesCleared = 0;
        gameOver = false;
        spawnnewpiece();
        lastDrop = millis();
    }
}