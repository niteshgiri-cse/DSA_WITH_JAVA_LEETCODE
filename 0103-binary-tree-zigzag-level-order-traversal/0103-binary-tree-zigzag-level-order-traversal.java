/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        Queue<TreeNode> q=new LinkedList<>();
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) return ans;
        q.add(root);
        int count=1;
        while(!q.isEmpty()){
            int cnt=q.size();
            ArrayList<Integer> ls=new ArrayList<>();
            for(int i=0;i<cnt;i++){
                TreeNode curr=q.poll();
                ls.add(curr.val);
                if(curr.left!=null) q.add(curr.left);
                if(curr.right!=null) q.add(curr.right);
            }
            if(count%2==1){
                ans.add(ls);
            }else{
                ArrayList<Integer> temp=new ArrayList<>();
                for(int j=ls.size()-1;j>=0;j--){
                    temp.add(ls.get(j));
                }
                ans.add(temp);
            }
            count++;
        }
        return ans;

        
    }
}