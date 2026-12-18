class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        if (n == 0 || s.charAt(0) == '0') return 0;

        int prev2 = 1; // ways to decode empty prefix (dp[i - 2])
        int prev1 = 1; // ways to decode s[0..0] (dp[i - 1])

        for (int i = 1; i < n; i++) {
            int current = 0;

            // Single-digit decode: '1'..'9'
            if (s.charAt(i) != '0') {
                current += prev1;
            }

            // Two-digit decode: "10".."26"
            int twoDigit = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
            if (twoDigit >= 10 && twoDigit <= 26) {
                current += prev2;
            }

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}