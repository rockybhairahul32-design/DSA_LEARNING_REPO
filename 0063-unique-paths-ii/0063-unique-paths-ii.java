class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];

        dp[0] = obstacleGrid[0][0] == 1 ? 0 : 1;

        for (int col = 1; col < n; col++) {
            dp[col] = obstacleGrid[0][col] == 1 ? 0 : dp[col - 1];
        }

        for (int row = 1; row < m; row++) {
            dp[0] = obstacleGrid[row][0] == 1 ? 0 : dp[0];
            for (int col = 1; col < n; col++) {
                if (obstacleGrid[row][col] == 1) {
                    dp[col] = 0;
                } else {
                    dp[col] += dp[col - 1];
                }
            }
        }

        return dp[n - 1];
    }
}