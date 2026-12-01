class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Deque<TreeNode> pStack = new ArrayDeque<>();
        Deque<TreeNode> qStack = new ArrayDeque<>();

        findNode(root, p, pStack);
        findNode(root, q, qStack);

        while (pStack.size() != qStack.size()){
            if(pStack.size() > qStack.size()){
                pStack.pop();
            }
            else {
                qStack.pop();
            }
        }

        while (pStack.peek() != qStack.peek()){
            pStack.pop();
            qStack.pop();
        }
        return pStack.pop();
      
        
    }
    public void findNode(TreeNode root, TreeNode a, Deque<TreeNode> path){

        path.push(root);
        if (a.val > root.val){
            findNode(root.right, a, path);
        } else if (a.val < root.val) {
            findNode(root.left, a, path);
        }
        //hence we found it;
    }
}