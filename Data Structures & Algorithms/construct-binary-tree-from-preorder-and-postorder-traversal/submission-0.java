class Solution {
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        Map<Integer, Integer> postIndex = new HashMap<>();

        for (int j = 0; j < postorder.length; j++) {
            postIndex.put(postorder[j], j);
        }

        return helper(preorder, postIndex, 0, 0, preorder.length);
    }

    private TreeNode helper(int[] preorder, Map<Integer, Integer> postIndex,
                            int preIndex, int postStart, int size) {
        if (size == 0) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[preIndex]);

        if (size == 1) {
            return root;
        }

        int leftChild = preorder[preIndex + 1];
        int leftEnd = postIndex.get(leftChild);
        int leftSize = leftEnd - postStart + 1;
        int rightSize = size - 1 - leftSize;

        root.left = helper(preorder, postIndex,
                           preIndex + 1, postStart, leftSize);

        root.right = helper(preorder, postIndex,
                            preIndex + 1 + leftSize, leftEnd + 1, rightSize);

        return root;
    }
}