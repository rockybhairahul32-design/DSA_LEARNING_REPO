class Solution {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        if (word.length() > m * n) {
            return false;
        }

        int[] freq = new int[128];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                freq[board[i][j]]++;
            }
        }
        for (int k = 0; k < word.length(); k++) {
            if (--freq[word.charAt(k)] < 0) {
                return false;
            }
        }

        String target = word;
        char first = word.charAt(0);
        char last = word.charAt(word.length() - 1);
        int firstCount = 0;
        int lastCount = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == first) firstCount++;
                if (board[i][j] == last) lastCount++;
            }
        }
        if (lastCount < firstCount) {
            target = new StringBuilder(word).reverse().toString();
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == target.charAt(0) && dfs(board, target, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int idx) {
        if (idx == word.length() - 1) {
            return true;
        }

        char saved = board[r][c];
        board[r][c] = '#';

        for (int[] d : DIRS) {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length
                    && board[nr][nc] == word.charAt(idx + 1)) {
                if (dfs(board, word, nr, nc, idx + 1)) {
                    board[r][c] = saved;
                    return true;
                }
            }
        }

        board[r][c] = saved;
        return false;
    }
}