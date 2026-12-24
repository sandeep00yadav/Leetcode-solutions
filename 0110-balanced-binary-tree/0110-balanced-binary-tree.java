class Solution {
    public int maxDepth(TreeNode root) {
      if(root==null){
        return 0;
      }  
      return 1+Math.max(maxDepth(root.left),maxDepth(root.right));
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }
        int LH=maxDepth(root.left);
        int RH=maxDepth(root.right);
        if(Math.abs(LH-RH)>1){
            return false;
        }
        return isBalanced(root.left)&&isBalanced(root.right);
    }
}