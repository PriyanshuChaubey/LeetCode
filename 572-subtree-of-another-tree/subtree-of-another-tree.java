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
    // String preOrderTraversal(TreeNode node){
    //     if(node == null){
    //         return "null";
    //     }
    //     StringBuilder str = new StringBuilder("^");
    //     str.append(node.val);
    //     str.append(preOrderTraversal(node.left));
    //     str.append(preOrderTraversal(node.right));

    //     return str.toString();
    // }

    boolean isIdentical(TreeNode node, TreeNode subNode){
        if(node == null || subNode == null) return node == subNode;

        return node.val == subNode.val && isIdentical(node.left, subNode.left) && isIdentical(node.right, subNode.right);
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // String fullTree = preOrderTraversal(root);
        // String subTree = preOrderTraversal(subRoot);

        // return fullTree.contains(subTree);




        if(root == null || subRoot == null) return root == subRoot;

        if(root.val == subRoot.val && isIdentical(root, subRoot)){
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
}