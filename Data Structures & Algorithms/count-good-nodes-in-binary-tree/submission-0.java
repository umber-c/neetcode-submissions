class Solution {
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return countGood(root, root.val);
    }

    private int countGood(TreeNode node, int max) {
        if (node == null) {
            return 0;
        }

        int countHere = 0;

        if (node.val >= max) {
            countHere = 1;
            max = node.val;
        }

        int leftCount = countGood(node.left, max);
        int rightCount = countGood(node.right, max);

        return countHere + leftCount + rightCount;
    }
}