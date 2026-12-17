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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> list = new LinkedList<>();
        // Stack<TreeNode> stack = new Stack<>();
        // TreeNode lvn = null;
        // while(root != null || !stack.isEmpty()){
        //     while(root != null){
        //         stack.push(root);
        //         root = root.left;
        //     }
        //     TreeNode prevnode = stack.peek();
        //     if(prevnode.right != null && lvn != prevnode.right){
        //         root = prevnode.right;
        //     }
        //     else{
        //         list.add(prevnode.val);
        //         lvn = stack.pop();
        //     }
        // }
        if(root == null) return list;
        list.addAll(postorderTraversal(root.left));
        list.addAll(postorderTraversal(root.right));
        list.add(root.val);
        return list;
    }
}