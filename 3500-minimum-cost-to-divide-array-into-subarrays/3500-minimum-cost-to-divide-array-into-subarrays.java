import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        // dp[i] = minimum cost to partition the prefix nums[0..i-1]
        // (with each cut adding +k * suffixCost to all remaining elements)
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // Subarray nums[j..i-1]:
                // Base cost: prefNums[i] * (prefCost[i] - prefCost[j])
                // Extra k * (prefCost[n] - prefCost[j]) pays for shifting this subarray
                // and every subarray after it by +1 in the order index.
                long subCost = prefNums[i] * (prefCost[i] - prefCost[j])
                             + (long) k * (prefCost[n] - prefCost[j]);
                dp[i] = Math.min(dp[i], dp[j] + subCost);
            }
        }
        return dp[n];
    }
}