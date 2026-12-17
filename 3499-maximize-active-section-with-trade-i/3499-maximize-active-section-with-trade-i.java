import java.util.*;

class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        String t = "1" + s + "1";

        int totalOnesInS = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') {
                totalOnesInS++;
            }
        }

        // Group consecutive identical characters as {char, runLength}
        List<int[]> runs = new ArrayList<>();
        int i = 0;
        while (i < t.length()) {
            int j = i;
            while (j < t.length() && t.charAt(j) == t.charAt(i)) {
                j++;
            }
            runs.add(new int[]{t.charAt(i), j - i});
            i = j;
        }

        // For a '1'-run flanked by two '0'-runs of lengths a and b,
        // converting the '1'-run to '0's and flipping the merged '0'-run
        // of length (a + k + b) to '1's yields net gain = (a + k + b) - k = a + b.
        int maxGain = 0;
        for (int idx = 1; idx + 1 < runs.size(); idx++) {
            if (runs.get(idx)[0] == '1' &&
                runs.get(idx - 1)[0] == '0' &&
                runs.get(idx + 1)[0] == '0') {
                int leftZeros = runs.get(idx - 1)[1];
                int rightZeros = runs.get(idx + 1)[1];
                maxGain = Math.max(maxGain, leftZeros + rightZeros);
            }
        }

        return totalOnesInS + maxGain;
    }
}