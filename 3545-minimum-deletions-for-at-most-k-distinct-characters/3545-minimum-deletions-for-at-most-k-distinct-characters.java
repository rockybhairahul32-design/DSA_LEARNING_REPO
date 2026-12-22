import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }

        int extra = counts.size() - k;
        if (extra <= 0) {
            return 0;
        }

        Collections.sort(counts);
        int deletions = 0;
        for (int i = 0; i < extra; i++) {
            deletions += counts.get(i);
        }
        return deletions;
    }
}