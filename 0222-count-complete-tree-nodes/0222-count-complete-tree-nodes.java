class Solution {
    public int left(TreeNode root){
        int h=0;
        while(root!=null){
            h++;
            root=root.left;
        }
        return h;
    }
    public int right(TreeNode root){
        int h=0;
        while(root!=null){
            h++;
            root=root.right;
        }
        return h;
    }
    public int countNodes(TreeNode root) {
        if(root == null){
            return 0;
        }
        int l= left(root);
        int r = right(root);
        if (l==r){
           return (1 << l) - 1; 
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}