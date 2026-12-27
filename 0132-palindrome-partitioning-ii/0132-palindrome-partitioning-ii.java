class Solution {
    public int minCut(String s) {
        int n = s.length();
        if (n <= 1) {
            return 0;
        }

        int[] cuts = new int[n];
        for (int i = 0; i < n; i++) {
            cuts[i] = i;
        }

        for (int center = 0; center < n; center++) {
            expand(s, center, center, cuts);
            expand(s, center, center + 1, cuts);
        }

        return cuts[n - 1];
    }

    private void expand(String s, int left, int right, int[] cuts) {
        int n = s.length();
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            if (left == 0) {
                cuts[right] = 0;
            } else {
                cuts[right] = Math.min(cuts[right], cuts[left - 1] + 1);
            }
            left--;
            right++;
        }
    }
}