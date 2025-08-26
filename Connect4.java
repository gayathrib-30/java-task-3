import java.util.Scanner;

public class Connect4 {
    private static final int ROWS = 6;
    private static final int COLS = 7;
    private static final char EMPTY = ' ';
    private static final char PLAYER_ONE = 'X';
    private static final char PLAYER_TWO = 'O';
    private static char[][] board = new char[ROWS][COLS];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeBoard();
        boolean playerOneTurn = true;
        boolean gameWon = false;

        while (true) {
            printBoard();
            int col = getPlayerMove(playerOneTurn ? PLAYER_ONE : PLAYER_TWO);
            if (makeMove(playerOneTurn ? PLAYER_ONE : PLAYER_TWO, col)) {
                if (checkWin(playerOneTurn ? PLAYER_ONE : PLAYER_TWO)) {
                    gameWon = true;
                    break;
                }
                playerOneTurn = !playerOneTurn;
            } else {
                System.out.println("Column is full! Try a different column.");
            }

            if (isBoardFull()) {
                break;
            }
        }

        printBoard();
        if (gameWon) {
            System.out.println("Player " + (playerOneTurn ? "One" : "Two") + " wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }

    private static void initializeBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col] = EMPTY;
            }
        }
    }

    private static void printBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                System.out.print("|" + board[row][col]);
            }
            System.out.println("|");
        }
        for (int col = 0; col < COLS; col++) {
            System.out.print(" " + col);
        }
        System.out.println();
    }

    private static int getPlayerMove(char player) {
        int col;
        while (true) {
            System.out.print("Player " + player + ", enter column (0-6): ");
            col = scanner.nextInt();
            if (col >= 0 && col < COLS) {
                break;
            }
            System.out.println("Invalid column! Please enter a column between 0 and 6.");
        }
        return col;
    }

    private static boolean makeMove(char player, int col) {
        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][col] == EMPTY) {
                board[row][col] = player;
                return true;
            }
        }
        return false;
    }

    private static boolean checkWin(char player) {
        // Check horizontal
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS - 3; col++) {
                if (board[row][col] == player && board[row][col + 1] == player &&
                    board[row][col + 2] == player && board[row][col + 3] == player) {
                    return true;
                }
            }
        }

        // Check vertical
        for (int col = 0; col < COLS; col++) {
            for (int row = 0; row < ROWS - 3; row++) {
                if (board[row][col] == player && board[row + 1][col] == player &&
                    board[row + 2][col] == player && board[row + 3][col] == player) {
                    return true;
                }
            }
        }

        // Check diagonal (bottom-left to top-right)
        for (int row = 3; row < ROWS; row++) {
            for (int col = 0; col < COLS - 3; col++) {
                if (board[row][col] == player && board[row - 1][col + 1] == player &&
                    board[row - 2][col + 2] == player && board[row - 3][col + 3] == player) {
                    return true;
                }
            }
        }

        // Check diagonal (top-left to bottom-right)
        for (int row = 0; row < ROWS - 3; row++) {
            for (int col = 0; col < COLS - 3; col++) {
                if (board[row][col] == player && board[row + 1][col + 1] == player &&
                    board[row + 2][col + 2] == player && board[row + 3][col + 3] == player) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean isBoardFull() {
        for (int col = 0; col < COLS; col++) {
            if (board[0][col] == EMPTY) {
                return false;
            }
        }
        return true;
    }
}