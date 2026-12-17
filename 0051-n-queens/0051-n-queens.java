import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2 * n - 1]; // row - col + n - 1
        boolean[] antiDiag = new boolean[2 * n - 1]; // row + col

        backtrack(0, n, board, cols, mainDiag, antiDiag, result);
        return result;
    }

    private void backtrack(
            int row,
            int n,
            char[][] board,
            boolean[] cols,
            boolean[] mainDiag,
            boolean[] antiDiag,
            List<List<String>> result) {
        if (row == n) {
            List<String> configuration = new ArrayList<>(n);
            for (int r = 0; r < n; r++) {
                configuration.add(new String(board[r]));
            }
            result.add(configuration);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (cols[col] || mainDiag[d1] || antiDiag[d2]) {
                continue;
            }

            board[row][col] = 'Q';
            cols[col] = mainDiag[d1] = antiDiag[d2] = true;

            backtrack(row + 1, n, board, cols, mainDiag, antiDiag, result);

            board[row][col] = '.';
            cols[col] = mainDiag[d1] = antiDiag[d2] = false;
        }
    }
}