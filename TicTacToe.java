import java.util.Scanner;

public class TicTacToe {

    // 3x3 game board
    private static char[][] board = new char[3][3];
    private static char currentPlayer = 'X';

    // Initialize board with empty spaces
    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Display the current board
    private static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    // Check if move is valid
    private static boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ');
    }

    // Place player's mark on board
    private static void makeMove(int row, int col) {
        board[row][col] = currentPlayer;
    }

    // Switch turns between X and O
    private static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Check for a win
    private static boolean checkWin() {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) ||
                (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer)) {
                return true;
            }
        }

        // Check diagonals
        return ((board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) ||
                (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer));
    }

    // Check if board is full (draw)
    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Display game instructions
    private static void showInstructions() {
        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Instructions:");
        System.out.println("Player 1 is 'X' and Player 2 is 'O'.");
        System.out.println("Enter your move as 'row column' (e.g., 0 1 for top middle).");
        System.out.println("Rows and columns are indexed from 0 to 2.");
        System.out.println("The first player to align three marks wins!");
        System.out.println("---------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        showInstructions();

        while (playAgain) {
            initializeBoard();
            currentPlayer = 'X';
            boolean gameWon = false;

            while (true) {
                printBoard();
                System.out.println("Player " + currentPlayer + ", enter your move (row and column): ");

                int row, col;
                while (true) {
                    // Validate input
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid input! Enter numbers between 0 and 2.");
                        scanner.next(); // discard invalid input
                        continue;
                    }

                    row = scanner.nextInt();
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid input! Enter both row and column.");
                        scanner.next(); // discard invalid input
                        continue;
                    }
                    col = scanner.nextInt();

                    if (isValidMove(row, col)) {
                        break;
                    } else {
                        System.out.println("Invalid move! Try again.");
                    }
                }

                makeMove(row, col);

                // Check for win
                if (checkWin()) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameWon = true;
                    break;
                }

                // Check for draw
                if (isBoardFull()) {
                    printBoard();
                    System.out.println("It's a draw!");
                    break;
                }

                // Switch player
                switchPlayer();
            }

            // Ask if they want to play again
            System.out.print("Do you want to play again? (y/n): ");
            char response = scanner.next().toLowerCase().charAt(0);
            playAgain = (response == 'y');
        }

        System.out.println("Thanks for playing Tic Tac Toe!");
        scanner.close();
    }
}
