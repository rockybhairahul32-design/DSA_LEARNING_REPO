import java.util.*;

class Solution {
    private String s1, s2;
    private Map<Long, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        long key = (((long) i) << 32) | (((long) j) << 16) | (diff + 2000L);
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        boolean ok = false;

        // Expand numeric interpretations on s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            for (int val : expandNumbers(s1, i)) {
                int nextI = i + digitRunLength(s1, i, val);
                if (dfs(nextI, j, diff + val)) {
                    ok = true;
                    break;
                }
            }
        }
        // Expand numeric interpretations on s2
        else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            for (int val : expandNumbers(s2, j)) {
                int nextJ = j + digitRunLength(s2, j, val);
                if (dfs(i, nextJ, diff - val)) {
                    ok = true;
                    break;
                }
            }
        }
        // Both at letters and aligned
        else if (diff == 0) {
            if (i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
                ok = dfs(i + 1, j + 1, 0);
            }
        }
        // s1 has extra wildcard length ahead of s2
        else if (diff > 0) {
            if (j < s2.length() && Character.isLetter(s2.charAt(j))) {
                ok = dfs(i, j + 1, diff - 1);
            }
        }
        // s2 has extra wildcard length ahead of s1
        else {
            if (i < s1.length() && Character.isLetter(s1.charAt(i))) {
                ok = dfs(i + 1, j, diff + 1);
            }
        }

        memo.put(key, ok);
        return ok;
    }

    private int digitRunLength(String s, int start, int ignored) {
        int end = start;
        while (end < s.length() && Character.isDigit(s.charAt(end))) {
            end++;
        }
        return end - start;
    }

    private List<Integer> expandNumbers(String s, int start) {
        int end = start;
        while (end < s.length() && Character.isDigit(s.charAt(end))) {
            end++;
        }
        List<Integer> sums = new ArrayList<>();
        backtrackSums(s, start, end, 0, sums);
        return sums;
    }

    private void backtrackSums(String s, int idx, int end, int currentSum, List<Integer> out) {
        if (idx == end) {
            out.add(currentSum);
            return;
        }
        int num = 0;
        for (int k = idx; k < end; k++) {
            num = num * 10 + (s.charAt(k) - '0');
            backtrackSums(s, k + 1, end, currentSum + num, out);
        }
    }
}