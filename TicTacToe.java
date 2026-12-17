//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import processing.core.PApplet;

public class TicTacToe extends PApplet {

    public static void main(String[] args) {
        PApplet.main("TicTacToe", args);
    }

    public void settings() {
        size(1000, 500);
    }

    public void setup() {
    }


    int CELL_WIDTH = 150;
    int[][] boardGrid = new int[3][3];
    int turn = 1;
    int col = 0;
    int row = 0;
    int win = 0;

    public void draw() {
        background(150);

        // gets current column and row
        int hoverCol = mouseX / CELL_WIDTH;
        int hoverRow = mouseY / CELL_WIDTH;

        // draw grid loop
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int x = col * CELL_WIDTH;
                int y = row * CELL_WIDTH;
                if (row == hoverRow && col == hoverCol) {
                    fill(200, 220, 255); // yellow fill
                } else {
                    fill(255); // white fill
                }
                stroke(0);
                strokeWeight(4);
                rect(x, y, CELL_WIDTH, CELL_WIDTH); // draws one square in the board

                if (boardGrid[col][row] == 1) {
                    // draw an X
                    line(x + 10, y + 10, x + CELL_WIDTH - 10, y + CELL_WIDTH - 10);
                    line(x + 10, y + 140, x + CELL_WIDTH - 10, y + 10);

                } else if (boardGrid[col][row] == 2) {
                    // draw an O
                    circle(x + 75, y + 75, 130);

                }
            }
        }

        // The strip at the bottom says where the mouse is
        fill(0);
        if (hoverRow < 3 && hoverCol < 3) {
            text("row " + hoverRow + ", col " + hoverCol, 10, 475);
        } else {
            text("off the board", 10, 328);
        }
        if (win == 1) {
            fill(0);
            textSize(32);
            text("Game Over!", 520, 150);
            text("X Wins!", 520, 200);
        } else if (win == 2) {
            fill(0);
            textSize(32);
            text("Game Over!", 520, 150);
            text("0 Wins!", 520, 200);
        }
    }

    public int checkWinner() {
        int win = 0;
        if (boardGrid[col][row] == 1) { // if the most recent piece is X


            if ((col == 0 && row == 0) || (col == 2 && row == 2)) { // IF TOP LEFT OR BOTTOM RIGHT WAS CLICKED
                if (boardGrid[(col + 1) % 3][row] == 1 && boardGrid[(col + 2) % 3][row] == 1) { // checking full row
                    win = 1;
                } else if (boardGrid[col][(row + 1) % 3] == 1 && boardGrid[col][(row + 2) % 3] == 1) { // checking full col
                    win = 1;
                } else if (boardGrid[(col + 1) % 3][(row + 1) % 3] == 1 && boardGrid[(col + 2) % 3][(row + 2) % 3] == 1) { // checking diagonal
                    win = 1;
                }
            } else if ((col == 2 && row == 0) || (col == 0 && row == 2)) { // IF TOP RIGHT OR BOTTOM LEFT WAS CLICKED
                if (boardGrid[(col + 1) % 3][row] == 1 && boardGrid[(col + 2) % 3][row] == 1) { // checking full row
                    win = 1;
                } else if (boardGrid[col][(row + 1) % 3] == 1 && boardGrid[col][(row + 2) % 3] == 1) { // checking full col
                    win = 1;
                } else if (boardGrid[(col + 1) % 3][(row + 2) % 3] == 1 && boardGrid[(col + 2) % 3][(row + 1) % 3] == 1) { // checking diagonal
                    win = 1;
                }
            } else {
                if (boardGrid[(col + 1) % 3][row] == 1 && boardGrid[(col + 2) % 3][row] == 1) { // checking full row
                    win = 1;
                } else if (boardGrid[col][(row + 1) % 3] == 1 && boardGrid[col][(row + 2) % 3] == 1) { // checking full col
                    win = 1;
                }
            }
        }

        if (boardGrid[col][row] == 2) { // if O is the recent one
            if ((col == 0 && row == 0) || (col == 2 && row == 2)) { // IF TOP LEFT OR BOTTOM RIGHT WAS CLICKED
                if (boardGrid[(col + 1) % 3][row] == 2 && boardGrid[(col + 2) % 3][row] == 2) { // checking full row
                    win = 2;
                } else if (boardGrid[col][(row + 1) % 3] == 2 && boardGrid[col][(row + 2) % 3] == 2) { // checking full col
                    win = 2;
                } else if (boardGrid[(col + 1) % 3][(row + 1) % 3] == 2 && boardGrid[(col + 1) % 3][(row + 2) % 3] == 2) { // checking diagonal
                    win = 2;
                }
            } else if ((col == 2 && row == 0) || (col == 0 && row == 2)) { // IF TOP RIGHT OR BOTTOM LEFT WAS CLICKED
                if (boardGrid[(col + 1) % 3][row] == 2 && boardGrid[(col + 2) % 3][row] == 2) { // checking full row
                    win = 2;
                } else if (boardGrid[col][(row + 1) % 3] == 2 && boardGrid[col][(row + 2) % 3] == 2) { // checking full col
                    win = 2;
                } else if (boardGrid[(col + 1) % 3][(row + 2) % 3] == 2 && boardGrid[(col + 2) % 3][(row + 1) % 3] == 2) { // checking diagonal
                    win = 2;
                }
            } else {
                if (boardGrid[(col + 1) % 3][row] == 2 && boardGrid[(col + 2) % 3][row] == 2) { // checking full row
                    win = 2;
                } else if (boardGrid[col][(row + 1) % 3] == 2 && boardGrid[col][(row + 2) % 3] == 2) { // checking full col
                    win = 2;
                }
            }
        }

        return win;
    }

    public void mousePressed() {
        // gets current column and row
        col = mouseX / CELL_WIDTH;
        row = mouseY / CELL_WIDTH;

        if (boardGrid[col][row] != 0)
            return;
        else if (turn % 2 == 0) // even / O
            boardGrid[col][row] = 2;
        else  // odd / X
            boardGrid[col][row] = 1;
        turn++;

        win = checkWinner();

        if (win == 1) {
            System.out.println("X wins!");

        } else if (win == 2) {
            System.out.println("0 wins!");
        }
    }
}
