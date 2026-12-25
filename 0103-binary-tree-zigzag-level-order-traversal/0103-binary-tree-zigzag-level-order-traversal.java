//Same Code of Level order but phile mark kar do leftoright true 
//  fir last main agar !lefttoright too reverse kar doo
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        Queue<TreeNode>q=new ArrayDeque <>();
        if(root==null){
            return ans;
        }
        Boolean LtoR=true;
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
            if(LtoR == false){
                Collections.reverse(L);
            }
            ans.add(L);
            LtoR=!LtoR;
        }
        return ans;
    }
}