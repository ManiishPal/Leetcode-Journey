
class Solution {

    public List<Integer> rightSideView(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        int height = getHeight(root);

        for (int level = 0; level < height; level++) {

            result.add(findRightmost(root, level));
        }

        return result;
    }

    private int getHeight(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return 1 + Math.max(
            getHeight(node.left),
            getHeight(node.right)
        );
    }

    private int findRightmost(TreeNode node, int level) {

        if (node == null) {
            return -1;
        }

        if (level == 0) {
            return node.val;
        }

        int right = findRightmost(node.right, level - 1);

        if (right != -1) {
            return right;
        }

        return findRightmost(node.left, level - 1);
    }
}
