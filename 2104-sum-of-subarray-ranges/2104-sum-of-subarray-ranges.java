import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        Deque<Integer> minStack = new ArrayDeque<>();
        Deque<Integer> maxStack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            int currMin = (i == n) ? Integer.MIN_VALUE : nums[i];
            int currMax = (i == n) ? Integer.MAX_VALUE : nums[i];

            while (!minStack.isEmpty() && nums[minStack.peek()] >= currMin) {
                int mid = minStack.pop();
                int left = minStack.isEmpty() ? -1 : minStack.peek();
                ans -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            minStack.push(i);

            while (!maxStack.isEmpty() && nums[maxStack.peek()] <= currMax) {
                int mid = maxStack.pop();
                int left = maxStack.isEmpty() ? -1 : maxStack.peek();
                ans += (long) nums[mid] * (mid - left) * (i - mid);
            }
            maxStack.push(i);
        }

        return ans;
    }
}