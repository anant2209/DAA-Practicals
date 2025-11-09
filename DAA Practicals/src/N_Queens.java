public class N_Queens {

    static int N = 8;              // You can change N for different board sizes
    static int[] board = new int[N];

    public static void main(String[] args) {
        solveNQueens(0);
    }

    // Backtracking function
    static void solveNQueens(int row) {
        if (row == N) {
            printBoard();
            return;
        }

        for (int col = 0; col < N; col++) {
            if (isSafe(row, col)) {
                board[row] = col;          // Place queen
                solveNQueens(row + 1);     // Recurse for next row
            }
        }
    }

    // Check if it's safe to place a queen
    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col || Math.abs(board[i] - col) == row - i)
                return false;
        }
        return true;
    }

    // Print the board
    static void printBoard() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i] == j ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
