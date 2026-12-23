class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long currentAppeal = 0;
        long totalAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            currentAppeal += i - last[idx];
            totalAppeal += currentAppeal;
            last[idx] = i;
        }

        return totalAppeal;
    }
}