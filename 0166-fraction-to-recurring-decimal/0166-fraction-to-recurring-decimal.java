import java.util.HashMap;
import java.util.Map;

class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        if ((numerator < 0) ^ (denominator < 0)) {
            sb.append('-');
        }

        long dividend = Math.abs((long) numerator);
        long divisor = Math.abs((long) denominator);

        sb.append(dividend / divisor);
        long remainder = dividend % divisor;
        if (remainder == 0) {
            return sb.toString();
        }

        sb.append('.');
        Map<Long, Integer> remainderToIndex = new HashMap<>();

        while (remainder != 0) {
            if (remainderToIndex.containsKey(remainder)) {
                int start = remainderToIndex.get(remainder);
                sb.insert(start, '(');
                sb.append(')');
                break;
            }

            remainderToIndex.put(remainder, sb.length());
            remainder *= 10;
            sb.append(remainder / divisor);
            remainder %= divisor;
        }

        return sb.toString();
    }
}