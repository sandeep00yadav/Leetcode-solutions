class Solution {
    public boolean isValidBST(TreeNode root) {
        // helper function bana ke call krke retun kar diye 
        return valid(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    public boolean valid(TreeNode root,long min,long max) {
        if(root==null) return true;
        // agar root ki val min se coti hai ya root ki value max se badi hai too false 
        if(root.val<=min||root.val>=max) return false;
        // left check , right check 
        // left mein root left pe aur min left mein hona chiye aur large value root ki
        return valid(root.left,min,root.val)&& valid(root.right,root.val,max);
    }
}