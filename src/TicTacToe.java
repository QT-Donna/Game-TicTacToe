// "Tic Tac Toe" - Project
// Start: Fri, 18. December 2026

import java.util.Scanner;

public class TicTacToe {

    private static final char[] board = new char[9];

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char player = 'X';
        int moves = 0;

        // Fill the board with empty spaces
        for (int i = 0; i < 9; i++) {
            board[i] = ' ';
        }

        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("Enter a number from 1-9 to place your mark:");
        System.out.println(" 1 | 2 | 3 ");
        System.out.println("---+---+---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("---+---+---");
        System.out.println(" 7 | 8 | 9 ");

        while (true) {
            printBoard();
            System.out.println("Player " + player + ", choose a field (1-9): ");

            // Make sure the input is a number
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt() - 1;

            // Check that the field is valid and still free
            if (choice < 0 || choice > 8) {
                System.out.println("Invalid field. Choose between 1 and 9.");
                continue;
            }
            if (board[choice] != ' ') {
                System.out.println("That field is already taken!");
                continue;
            }

            board[choice] = player;
            moves++;

            if (hasWon(player)) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                System.out.println("Goodbye.");
                break;
            }
            if (moves == 9) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            // Switch player
            player = (player == 'X') ? 'O' : 'X';
        }

        scanner.close();
    }

    private static void printBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    private static boolean hasWon(char p) {
        int[][] winLines = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},   // rows
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},   // columns
                {0, 4, 8}, {2, 4, 6}               // diagonals
        };

        for (int[] line : winLines) {
            if (board[line[0]] == p && board[line[1]] == p && board[line[2]] == p) {
                return true;
            }
        }
        return false;
    }

}