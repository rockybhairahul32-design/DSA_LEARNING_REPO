class Solution {
    public int totalNQueens(int n) {
        boolean[] cols = new boolean[n];
        boolean[] mainDiag = new boolean[2 * n - 1];
        boolean[] antiDiag = new boolean[2 * n - 1];
        return backtrack(0, n, cols, mainDiag, antiDiag);
    }

    private int backtrack(
            int row,
            int n,
            boolean[] cols,
            boolean[] mainDiag,
            boolean[] antiDiag) {
        if (row == n) {
            return 1;
        }

        int count = 0;
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (cols[col] || mainDiag[d1] || antiDiag[d2]) {
                continue;
            }

            cols[col] = mainDiag[d1] = antiDiag[d2] = true;
            count += backtrack(row + 1, n, cols, mainDiag, antiDiag);
            cols[col] = mainDiag[d1] = antiDiag[d2] = false;
        }

        return count;
    }
}