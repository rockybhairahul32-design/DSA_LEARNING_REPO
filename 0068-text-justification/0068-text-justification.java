import java.util.*;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int n = words.length;
        int i = 0;

        while (i < n) {
            int j = i;
            int lineChars = 0;

            // Greedily pack as many words as fit with at least 1 space between words
            while (j < n && lineChars + words[j].length() + (j - i) <= maxWidth) {
                lineChars += words[j].length();
                j++;
            }

            int numWords = j - i;
            int gaps = numWords - 1;
            int totalSpaces = maxWidth - lineChars;
            StringBuilder line = new StringBuilder();

            // Last line or single word on line -> left-justified
            if (j == n || numWords == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(' ');
                    }
                    line.append(words[k]);
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } else {
                // Full justification with extra spaces on the left gaps
                int evenSpace = totalSpaces / gaps;
                int extraSpace = totalSpaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int spacesToAdd = evenSpace + ((k - i) < extraSpace ? 1 : 0);
                        for (int s = 0; s < spacesToAdd; s++) {
                            line.append(' ');
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }
}