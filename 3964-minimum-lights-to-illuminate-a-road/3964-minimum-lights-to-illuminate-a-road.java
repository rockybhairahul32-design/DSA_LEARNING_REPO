class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int added = 0;
        int cover = 0;
        int i = 0;

        while (i < n) {
            cover += diff[i];
            if (cover > 0) {
                i++;
            } else {
                // Place an additional bulb at min(n - 1, i + 1), covering [i, i + 2].
                added++;
                int next = i + 3;
                // Drain difference-array deltas for skipped positions (i + 1 and i + 2).
                for (int k = i + 1; k < Math.min(n, next); k++) {
                    cover += diff[k];
                }
                i = next;
            }
        }

        return added;
    }
}