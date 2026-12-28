class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n=preorder.length;
        return  build(0,n-1,0,n-1,preorder,inorder);
    }
    public TreeNode build(int preL,int preH,int inL,int inH,int[] preorder, int[] inorder) {
        if(inL>inH){
            return null;
        }
        int val=preorder[preL];
        TreeNode root=new TreeNode(val);
        int r=0;
        for(int i=inL;i<=inH;i++){
            if(inorder[i]==val){
                r=i;
                break;
            }
        }
        int cnt=r-inL;
        root.left=build(preL+1,preL+cnt,inL,r-1,preorder,inorder);
        root.right=build(preL+cnt+1,preH,r+1,inH,preorder,inorder);
        return root;
    }
}