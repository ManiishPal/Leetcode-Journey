
class Solution {

    int maxLength = 0;

    public int longestZigZag(TreeNode root) {

        dfs(root, 0, 0);

        return maxLength;
    }

    private void dfs(TreeNode node, int left, int right) {

        if (node == null) {
            return;
        }

        // Update maximum ZigZag length
        maxLength = Math.max(maxLength,
                    Math.max(left, right));

        // Move to left child:
        // Next direction must be right.
        dfs(node.left, right + 1, 0);

        // Move to right child:
        // Next direction must be left.
        dfs(node.right, 0, left + 1);
    }
}
