//Queue mein root add karo
//Current level ka count nikalo
//Node remove karo → L mein add karo
//Left aur Right child Queue mein add karo
//temp ko L mein add karo
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
        Queue<TreeNode>q=new ArrayDeque<>();
        if(root==null){
            return ans;
        }
        q.add(root);
        while(!q.isEmpty()){
            int count=q.size();
            List<Integer>L=new ArrayList<>();
            for(int i=0;i<count;i++){
                root=q.remove();
                L.add(root.val);
                if(root.left!=null){
                    q.add(root.left);
                }
                if(root.right!=null){
                    q.add(root.right);
                }
            }
            ans.add(L);
        }
        return ans;
    }
}
