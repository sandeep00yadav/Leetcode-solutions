class Solution {
    static int max_sum;
    public int maxPathSum(TreeNode root) {
      max_sum=Integer.MIN_VALUE;
      solve(root);
      return max_sum;  
    }
    public int solve(TreeNode root) {
      if(root==null){
        return 0;
      }
      int left=Math.max(0,solve(root.left));
      int right=Math.max(0,solve(root.right));
      int root_accha=root.val;
      int dono_se1_accha=Math.max(right,left)+root.val;
      int neeche_he_accha=left+right+root.val;
      max_sum=Math.max( max_sum,neeche_he_accha);
      return root.val+Math.max(left,right);
    }
}