
class Solution {

    public TreeNode lowestCommonAncestor(
        TreeNode root, TreeNode p, TreeNode q) {

        List<TreeNode> pathP = new ArrayList<>();
        List<TreeNode> pathQ = new ArrayList<>();

        findPath(root, p, pathP);
        findPath(root, q, pathQ);

        TreeNode answer = null;

        int i = 0;

        while (i < pathP.size() &&
               i < pathQ.size()) {

            if (pathP.get(i) == pathQ.get(i)) {

                answer = pathP.get(i);

            } else {
                break;
            }

            i++;
        }

        return answer;
    }

    private boolean findPath(
        TreeNode node,
        TreeNode target,
        List<TreeNode> path) {

        if (node == null) {
            return false;
        }

        path.add(node);

        if (node == target) {
            return true;
        }

        if (findPath(node.left, target, path)) {
            return true;
        }

        if (findPath(node.right, target, path)) {
            return true;
        }

        path.remove(path.size() - 1);

        return false;
    }
}
