
class Solution {

    public int pathSum(TreeNode root, int targetSum) {

        if (root == null) {
            return 0;
        }

        return countPathsFrom(root, targetSum)
                + pathSum(root.left, targetSum)
                + pathSum(root.right, targetSum);
    }

    private int countPathsFrom(TreeNode node, long target) {

        if (node == null) {
            return 0;
        }

        int count = 0;

        if (node.val == target) {
            count++;
        }

        count += countPathsFrom(
            node.left, target - node.val
        );

        count += countPathsFrom(
            node.right, target - node.val
        );

        return count;
    }
}
