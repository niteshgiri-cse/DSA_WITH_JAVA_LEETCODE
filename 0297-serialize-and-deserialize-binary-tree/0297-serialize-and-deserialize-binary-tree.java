/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null) return "N,";
        Queue<TreeNode> q=new LinkedList<>();
        StringBuilder sb=new StringBuilder();
        q.add(root);
        sb.append(root.val+",");
        while(!q.isEmpty()){
            int count=q.size();
            for(int i=0;i<count;i++){
                TreeNode curr=q.poll();
                if(curr.left!=null){
                    q.add(curr.left);
                    sb.append(curr.left.val+",");
                }else{
                    sb.append("N,");
                }
                if(curr.right!=null){
                    q.add(curr.right);
                    sb.append(curr.right.val+",");
                }else{
                    sb.append("N,");
                }
            } 
        }
        return sb.toString();
        
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr=data.split(",");
        if(arr[0].equals("N")) return null;
        Queue<TreeNode> q=new LinkedList<>();
        TreeNode root=new TreeNode(Integer.valueOf(arr[0]));
        q.add(root);
        int i=1;
        while(!q.isEmpty()){
            int count=q.size();
            for(int k=0;k<count;k++){
                TreeNode curr=q.poll();
                if(!arr[i].equals("N")){
                    curr.left=new TreeNode(Integer.valueOf(arr[i]));
                    q.add(curr.left);
                }
                i++;
                if(!arr[i].equals("N")){
                    curr.right=new TreeNode(Integer.valueOf(arr[i]));
                    q.add(curr.right);
                }
                i++;                
            }
        }
        return root;

    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));