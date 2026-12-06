/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    private int max;
    public int maxPathSum(TreeNode root) {
        max = Integer.MIN_VALUE;
        bestPathfrom(root);
        return max;
      

    }
    private int bestPathfrom(TreeNode root) {
        if (root == null){
            return 0;
        }

        max = Math.max(root.val, max);

        int rootleft = bestPathfrom(root.left);
        int rootright = bestPathfrom(root.right);

        max = Math.max(max, rootleft + root.val);
        max = Math.max(max, rootright + root.val);
        max = Math.max(max, rootright + root.val + rootleft);

        int leftPath = rootleft + root.val;
        int rightPath = rootright + root.val;

        return Math.max(root.val, Math.max(leftPath, rightPath));

    }
        
}
