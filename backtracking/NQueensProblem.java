
package backtracking;

public class NQueensProblem {

    // Check whether placing a queen is safe
    static boolean isSafe(char[][] board, int row, int col) {

        // Check same column (above)
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < board.length; i--, j++) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    // N-Queens using backtracking
    public static void nQueens(char[][] board, int row) {

        // Base case
        if (row == board.length) {
            printBoard(board);
            return;
        }

        // Try placing queen in every column
        for (int j = 0; j < board.length; j++) {

            if (isSafe(board, row, j)) {

                // Place queen
                board[row][j] = 'Q';

                // Recursive call
                nQueens(board, row + 1);

                // Backtracking
                board[row][j] = '.';
            }
        }
    }

    // Print chessboard
    public static void printBoard(char[][] board) {

        System.out.println("_______ chess board _______");

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int n = 4;

        char[][] board = new char[n][n];

        // Initialize board
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        nQueens(board, 0);
    }
}
