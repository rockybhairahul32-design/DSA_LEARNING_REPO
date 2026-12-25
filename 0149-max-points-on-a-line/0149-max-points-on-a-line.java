import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {
            Map<Long, Integer> slopeCounts = new HashMap<>();
            int localMax = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                if (dx == 0) {
                    dy = 1;
                } else if (dy == 0) {
                    dx = 1;
                } else {
                    int g = gcd(Math.abs(dx), Math.abs(dy));
                    dx /= g;
                    dy /= g;
                    if (dx < 0) {
                        dx = -dx;
                        dy = -dy;
                    }
                }

                long key = (((long) dx + 20001L) << 32) | ((long) dy + 20001L);
                int count = slopeCounts.getOrDefault(key, 0) + 1;
                slopeCounts.put(key, count);
                if (count > localMax) {
                    localMax = count;
                }
            }

            ans = Math.max(ans, localMax + 1);
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}