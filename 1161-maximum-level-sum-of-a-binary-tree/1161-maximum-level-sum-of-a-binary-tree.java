
class Solution {

    public int maxLevelSum(TreeNode root) {

        int height = findHeight(root);

        int maxSum = Integer.MIN_VALUE;
        int answer = 1;

        for (int level = 1; level <= height; level++) {

            int currentSum = getLevelSum(root, level);

            if (currentSum > maxSum) {
                maxSum = currentSum;
                answer = level;
            }
        }

        return answer;
    }

    // Find maximum height of tree
    private int findHeight(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return 1 + Math.max(
            findHeight(node.left),
            findHeight(node.right)
        );
    }

    // Calculate sum of nodes at a particular level
    private int getLevelSum(TreeNode node, int level) {

        if (node == null) {
            return 0;
        }

        if (level == 1) {
            return node.val;
        }

        return getLevelSum(node.left, level - 1)
             + getLevelSum(node.right, level - 1);
    }
}
