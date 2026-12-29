class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = 1 << n;
        long[] dp = new long[fullMask];
        java.util.Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0L;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == Long.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) != 0) {
                    continue;
                }
                if ((mask & prereqMask[u]) == prereqMask[u]) {
                    int nextMask = mask | (1 << u);
                    long candidate = dp[mask] + (long) score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[fullMask - 1];
    }
}