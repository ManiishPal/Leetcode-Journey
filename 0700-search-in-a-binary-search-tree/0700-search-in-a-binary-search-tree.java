class Solution {
    public TreeNode searchBST(TreeNode root, int val) {

        if (root == null) {
            return null;
        }

        if (root.val == val) {
            return root;
        }

        TreeNode leftResult = searchBST(root.left, val);

        if (leftResult != null) {
            return leftResult;
        }

        return searchBST(root.right, val);
    }
}