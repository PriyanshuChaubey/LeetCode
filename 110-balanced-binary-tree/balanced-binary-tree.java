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
    // public int height(TreeNode node){
    //     if(node == null) return 0;

    //     int leftheight = height(node.left);
    //     int rightheight = height(node.right);

    //     return Math.max(leftheight, rightheight)+1;
    // }

    public int height(TreeNode node){
        if(node == null) return 0;

        int leftH = height(node.left);
        if(leftH == -1) return -1;

        int rightH = height(node.right);
        if(rightH == -1) return -1;

        if(Math.abs(leftH-rightH) > 1) return -1;

        return Math.max(leftH, rightH)+1;
    }
    public boolean isBalanced(TreeNode root) {
        // if(root == null){
        //     return true;
        // }

        // int leftH = height(root.left);
        // int rightH = height(root.right);

        // if(Math.abs(leftH-rightH) > 1){
        //     return false;
        // }

        //return isBalanced(root.left) && isBalanced(root.right);

        return height(root) != -1;
    }
}