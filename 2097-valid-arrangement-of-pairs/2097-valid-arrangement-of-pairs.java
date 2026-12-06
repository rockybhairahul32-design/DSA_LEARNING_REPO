import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degreeDiff = new HashMap<>(); // outDegree - inDegree

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            degreeDiff.put(u, degreeDiff.getOrDefault(u, 0) + 1);
            degreeDiff.put(v, degreeDiff.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degreeDiff.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        List<int[]> path = new ArrayList<>(pairs.length);
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> parentStack = new ArrayDeque<>();
        nodeStack.push(start);
        parentStack.push(-1);

        while (!nodeStack.isEmpty()) {
            int curr = nodeStack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pollFirst();
                nodeStack.push(next);
                parentStack.push(curr);
            } else {
                nodeStack.pop();
                int parent = parentStack.pop();
                if (parent != -1) {
                    path.add(new int[]{parent, curr});
                }
            }
        }

        Collections.reverse(path);
        return path.toArray(new int[0][]);
    }
}