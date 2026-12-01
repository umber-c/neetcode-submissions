class Solution {
    private int cntr;

    public int goodNodes(TreeNode root) {
        cntr = 0;
        if (root == null) {
            return 0;
        }

        visit(root, root.val);
        return cntr;
    }

    private void visit(TreeNode node, int max) {
        if (node == null) {
            return;
        }

        if (node.val >= max) {
            cntr++;
            max = node.val;
        }

        visit(node.left, max);
        visit(node.right, max);
    }
}