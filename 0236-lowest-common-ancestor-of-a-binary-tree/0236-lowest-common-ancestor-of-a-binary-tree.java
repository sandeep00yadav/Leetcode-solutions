/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null) return null;// agar root null hai too null return 
        if(root==p || root==q) return root;// agar root p ya q hai too root he return kar do
        TreeNode l=lowestCommonAncestor(root.left,p,q);// Current node ke left subtree mein p aur q ko search karo.
        TreeNode r=lowestCommonAncestor(root.right,p,q);// Current node ke right subtree mein p aur q ko search karo.
        if(l!=null&&r!=null)return root;//Agar left subtree mein ek node mil gaya aur right subtree mein doosra node mil gaya, toh current root hi dono ka common ancestor hai.
        return (l==null)?r:l;
        //- Agar left mein kuch nahi mila, toh right ka answer return karo.
        //Agar left mein mila, toh left ka answer return karo.
    }
}