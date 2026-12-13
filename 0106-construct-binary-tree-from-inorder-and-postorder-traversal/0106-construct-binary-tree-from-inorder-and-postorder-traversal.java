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
    public TreeNode helper(int[] in, int ist,int iend,int[] post,int pst,int pend){

        if (ist > iend || pst > pend) {
        return null;
        }
        TreeNode root=new TreeNode(post[pend]);
        int i=ist;
        while(post[pend]!=in[i]){
            i++;
        }
        int size=i-ist;
        root.left=helper(in,ist,i-1,post,pst,pst+size-1);
        root.right=helper(in,i+1,iend,post,pst+size,pend-1);
        return root;

    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n=inorder.length;
        return helper(inorder,0,n-1,postorder,0,n-1);
    }
}