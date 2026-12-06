import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) return result;

        int wordLen = words[0].length();
        int numWords = words.length;
        int totalLen = wordLen * numWords;
        if (s.length() < totalLen) return result;

        Map<String, Integer> targetCounts = new HashMap<>();
        for (String w : words) {
            targetCounts.put(w, targetCounts.getOrDefault(w, 0) + 1);
        }

        for (int offset = 0; offset < wordLen; offset++) {
            int left = offset;
            int matchedWords = 0;
            Map<String, Integer> windowCounts = new HashMap<>();

            for (int right = offset; right + wordLen <= s.length(); right += wordLen) {
                String word = s.substring(right, right + wordLen);

                if (!targetCounts.containsKey(word)) {
                    windowCounts.clear();
                    matchedWords = 0;
                    left = right + wordLen;
                } else {
                    windowCounts.put(word, windowCounts.getOrDefault(word, 0) + 1);
                    matchedWords++;

                    while (windowCounts.get(word) > targetCounts.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        windowCounts.put(leftWord, windowCounts.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }

                    if (matchedWords == numWords) {
                        result.add(left);
                        String leftWord = s.substring(left, left + wordLen);
                        windowCounts.put(leftWord, windowCounts.get(leftWord) - 1);
                        matchedWords--;
                        left += wordLen;
                    }
                }
            }
        }

        return result;
    }
}