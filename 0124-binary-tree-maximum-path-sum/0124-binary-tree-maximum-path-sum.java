class Solution {
    public int maxPathSum(TreeNode root) {
        int[] best = {Integer.MIN_VALUE};
        dfs(root, best);
        return best[0];
    }

    private int dfs(TreeNode node, int[] best) {
        if (node == null) {
            return 0;
        }

        int leftGain = Math.max(0, dfs(node.left, best));
        int rightGain = Math.max(0, dfs(node.right, best));

        best[0] = Math.max(best[0], node.val + leftGain + rightGain);
        return node.val + Math.max(leftGain, rightGain);
    }
}