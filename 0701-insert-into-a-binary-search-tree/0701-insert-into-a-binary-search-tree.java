class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
      if(root==null) {
      return new TreeNode(val);
      }
      if(val>root.val){// too fir right main insert kar do
       root.right=insertIntoBST(root.right,val);
      }
       else{
        root.left=insertIntoBST(root.left,val);
       }
     return root;
    }
}