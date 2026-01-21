import java.util.Scanner;
public class TicTacToe {
    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("===============================");
        System.out.println("        TIC TAC TOE GAME");
        System.out.println("===============================");
        System.out.println("Instructions:");
        System.out.println("- Player X goes first");
        System.out.println("- Enter row and column (0 to 2)");
        System.out.println("- Example input: 1 2");
        System.out.println("==============================\n");
        boolean playAgain;
        do {
            initializeBoard();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("Thanks for playing!");
        sc.close();
    }

    // Initialize board with empty spaces
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }
    // Main game loop
    static void playGame() {
        char currentPlayer = 'X';
        boolean gameOver = false;
        printBoard();
        while (!gameOver) {
            System.out.print("Player " + currentPlayer + " enter row and column: ");
            int row = sc.nextInt();
            int col = sc.nextInt();
            if (!isValidMove(row, col)) {
                System.out.println("Invalid move! Try again.\n");
                continue;
            }
            board[row][col] = currentPlayer;
            printBoard();
            if (checkWinner(currentPlayer)) {
                System.out.println(" Player " + currentPlayer + " wins!");
                gameOver = true;
            } else if (isBoardFull()) {
                System.out.println(" It's a draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }
    // Print 3x3 board with indexes
    static void printBoard() {
        System.out.println("    0   1   2");
        System.out.println("  -------------");

        for (int i = 0; i < 3; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " |");
            }
            System.out.println();
            System.out.println("  -------------");
        }
        System.out.println();
    }

    // Validate move
    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == ' ';
    }

    // Check win condition
    static boolean checkWinner(char p) {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p)
                return true;
        }

        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == p && board[1][j] == p && board[2][j] == p)
                return true;
        }

        // Diagonals
        if (board[0][0] == p && board[1][1] == p && board[2][2] == p)
            return true;

        if (board[0][2] == p && board[1][1] == p && board[2][0] == p)
            return true;

        return false;
    }

    // Check draw
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }

    // Ask to play again
    static boolean askPlayAgain() {
        System.out.print("Play again? (yes/no): ");
        String choice = sc.next().toLowerCase();
        System.out.println();
        return choice.equals("yes") || choice.equals("y");
    }
}