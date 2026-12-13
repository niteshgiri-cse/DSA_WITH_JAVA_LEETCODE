class Solution {
    public TreeNode helper(int[] preorder, int pleft, int pright, int[] inorder, int ileft, int iright) {

        if (pleft > pright || ileft > iright)
            return null;

        TreeNode root = new TreeNode(preorder[pleft]);

        int i = ileft;
        while (preorder[pleft] != inorder[i])
            i++;

        int size = i - ileft;

        root.left = helper(preorder,pleft + 1,pleft + size,inorder,ileft,i - 1);

        root.right = helper(preorder,
                pleft + size + 1,
                pright,
                inorder,
                i + 1,
                iright);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder, 0, preorder.length - 1,
                inorder, 0, inorder.length - 1);
    }
}