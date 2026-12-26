class Solution {
    public List<Integer> rightSideView(TreeNode root) {
      List<Integer>ans=new ArrayList<>();
      Queue<TreeNode>q=new ArrayDeque<>();
      if(root==null){
        return ans;
      } 
      q.add(root);
      while(!q.isEmpty()){
        int count=q.size();
        for(int i=0;i<count;i++){
            root=q.remove();
            if(i==count-1){
                ans.add(root.val);
            }
            if(root.left!=null){
                q.add(root.left);
            }
            if(root.right!=null){
                q.add(root.right);
            }
        }
      } 
      return ans;
    }
}