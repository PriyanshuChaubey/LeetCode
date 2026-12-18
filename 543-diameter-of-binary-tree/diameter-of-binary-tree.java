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
    int ans = 0;
    int height(TreeNode node){
        if(node == null){
            return 0;
        }

        int leftheight = height(node.left);
        int rightheight = height(node.right);

        ans = Math.max(leftheight+rightheight, ans);

        return Math.max(leftheight, rightheight)+1;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        // if(root == null) return 0;

        // int lefttree =  diameterOfBinaryTree(root.left);
        // int righttree =  diameterOfBinaryTree(root.right);

        // int currDiam = height(root.left) + height(root.right);

        // return Math.max(currDiam, Math.max(lefttree, righttree));


        height(root);

        return ans;
    }
}