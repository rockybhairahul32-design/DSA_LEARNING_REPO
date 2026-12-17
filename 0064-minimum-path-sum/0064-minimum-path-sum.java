class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];

        dp[0] = grid[0][0];
        for (int col = 1; col < n; col++) {
            dp[col] = dp[col - 1] + grid[0][col];
        }

        for (int row = 1; row < m; row++) {
            dp[0] += grid[row][0];
            for (int col = 1; col < n; col++) {
                dp[col] = grid[row][col] + Math.min(dp[col], dp[col - 1]);
            }
        }

        return dp[n - 1];
    }
}