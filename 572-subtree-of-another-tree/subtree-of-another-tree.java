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
    String preOrderTraversal(TreeNode node){
        if(node == null){
            return "null";
        }
        StringBuilder str = new StringBuilder("^");
        str.append(node.val);
        str.append(preOrderTraversal(node.left));
        str.append(preOrderTraversal(node.right));

        return str.toString();
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        String fullTree = preOrderTraversal(root);
        String subTree = preOrderTraversal(subRoot);

        return fullTree.contains(subTree);
    }
}