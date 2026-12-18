import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) {
            return result;
        }
        backtrack(s, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String s, int index, int part, StringBuilder current, List<String> result) {
        if (part == 4) {
            if (index == s.length()) {
                result.add(current.toString());
            }
            return;
        }

        // Pruning: remaining digits must fit in (4 - part) segments of length 1..3
        int remainingChars = s.length() - index;
        int remainingParts = 4 - part;
        if (remainingChars < remainingParts || remainingChars > remainingParts * 3) {
            return;
        }

        int prevLen = current.length();
        if (part > 0) {
            current.append('.');
        }

        for (int len = 1; len <= 3 && index + len <= s.length(); len++) {
            // Leading zero is only allowed if the segment is literally "0"
            if (len > 1 && s.charAt(index) == '0') {
                break;
            }

            int val = Integer.parseInt(s, index, index + len, 10);
            if (val > 255) {
                break;
            }

            current.append(s, index, index + len);
            backtrack(s, index + len, part + 1, current, result);
            current.setLength(prevLen + (part > 0 ? 1 : 0));
        }

        current.setLength(prevLen);
    }
}