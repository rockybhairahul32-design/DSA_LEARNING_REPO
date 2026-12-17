class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // L[i] = length of longest arithmetic subarray ending at i
        int[] L = new int[n];
        L[0] = 1;
        L[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
            ans = Math.max(ans, L[i]);
        }

        // R[i] = length of longest arithmetic subarray starting at i
        int[] R = new int[n];
        R[n - 1] = 1;
        R[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        // Try replacing each element nums[i]
        for (int i = 0; i < n; i++) {
            // 1. Extend only the left subarray by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            // 2. Extend only the right subarray by replacing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
            // 3. Bridge left and right subarrays by replacing nums[i]
            if (i > 0 && i < n - 1) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long d = diff / 2;

                    // Check if L[i - 1] matches the common difference d
                    boolean leftMatches = (i == 1) || ((long) nums[i - 1] - nums[i - 2] == d);
                    // Check if R[i + 1] matches the common difference d
                    boolean rightMatches = (i == n - 2) || ((long) nums[i + 2] - nums[i + 1] == d);

                    if (leftMatches && rightMatches) {
                        ans = Math.max(ans, L[i - 1] + 1 + R[i + 1]);
                    } else if (leftMatches) {
                        ans = Math.max(ans, L[i - 1] + 2);
                    } else if (rightMatches) {
                        ans = Math.max(ans, R[i + 1] + 2);
                    }
                }
            }
        }

        return ans;
    }
}