class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
       int n=inorder.length;
       return build(0,n-1,0,n-1,inorder,postorder); 
    }
    public TreeNode build(int postL,int postH,int inL,int inH,int[] inorder, int[] postorder) {
      if(inL>inH){
        return null;
      }
      int val=postorder[postH];
      TreeNode root=new TreeNode(val);
      int r=0;
      for(int i=inL;i<=inH;i++){
        if(inorder[i]==val){
            r=i;
            break;
        }
      }
      int cnt=r-inL;
      root.left=build(postL,postL+cnt-1,inL,r-1,inorder,postorder);
      root.right=build(postL+cnt,postH-1,r+1,inH,inorder,postorder);
      return root;
    }
}