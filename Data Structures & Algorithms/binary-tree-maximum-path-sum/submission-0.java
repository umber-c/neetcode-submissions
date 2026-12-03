class Solution {
    private int max;
    public int maxPathSum(TreeNode root) {
        max = Integer.MIN_VALUE;
        bestPathFrom(root);
        return max;
        
    }
    private int bestPathFrom (TreeNode root){
        if (root == null){
            return 0;
        }

        max = Math.max(root.val, max);
       
        int rootleft = bestPathFrom(root.left);
        int rootright = bestPathFrom(root.right);

        int leftPath = root.val + rootleft;
        int rightPath = root.val + rootright;

        max = Math.max(max, root.val + rootleft);
        max = Math.max(max, root.val + rootright);
        max = Math.max(max, root.val + rootright + rootleft);

        return Math.max(root.val, Math.max(leftPath, rightPath));
    }
}
