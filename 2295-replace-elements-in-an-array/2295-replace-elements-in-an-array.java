class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Since 1 <= nums[i], operations[i][j] <= 10^6, an array is faster than a HashMap
        int[] pos = new int[1000001];
        
        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }
        
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = pos[oldVal];
            nums[idx] = newVal;
            pos[newVal] = idx;
        }
        
        return nums;
    }
}