import java.util.*;

class Solution {
    private String beginWord;
    private Map<String, Integer> steps = new HashMap<>();
    private List<List<String>> ans = new ArrayList<>();

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) {
            return ans;
        }

        this.beginWord = beginWord;
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        steps.put(beginWord, 1);
        dict.remove(beginWord);

        int wordLen = beginWord.length();
        boolean foundEnd = false;

        while (!queue.isEmpty() && !foundEnd) {
            int size = queue.size();
            for (int s = 0; s < size; s++) {
                String word = queue.poll();
                int currStep = steps.get(word);

                char[] chars = word.toCharArray();
                for (int i = 0; i < wordLen; i++) {
                    char orig = chars[i];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == orig) continue;
                        chars[i] = ch;
                        String next = new String(chars);

                        if (dict.contains(next)) {
                            steps.put(next, currStep + 1);
                            dict.remove(next);
                            queue.offer(next);
                            if (next.equals(endWord)) {
                                foundEnd = true;
                            }
                        }
                    }
                    chars[i] = orig;
                }
            }
        }

        if (!steps.containsKey(endWord)) {
            return ans;
        }

        List<String> path = new ArrayList<>();
        path.add(endWord);
        dfs(endWord, path);
        return ans;
    }

    private void dfs(String word, List<String> path) {
        if (word.equals(beginWord)) {
            List<String> seq = new ArrayList<>(path);
            Collections.reverse(seq);
            ans.add(seq);
            return;
        }

        int currStep = steps.get(word);
        char[] chars = word.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char orig = chars[i];
            for (char ch = 'a'; ch <= 'z'; ch++) {
                if (ch == orig) continue;
                chars[i] = ch;
                String prev = new String(chars);

                if (steps.containsKey(prev) && steps.get(prev) == currStep - 1) {
                    path.add(prev);
                    dfs(prev, path);
                    path.remove(path.size() - 1);
                }
            }
            chars[i] = orig;
        }
    }
}