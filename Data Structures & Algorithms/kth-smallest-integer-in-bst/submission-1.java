class Solution {
    private int counter = 0;
    private int answer = 0;
    public int kthSmallest(TreeNode root, int k) {
        if (root == null) {
            return 0;
        }
        int left = kthSmallest(root.left, k);
		counter++;
		if (counter == k){
            answer = root.val;
            return answer;
		}
		int right = kthSmallest(root.right,k);
        return answer;
    }
}