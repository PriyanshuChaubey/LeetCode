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
    public boolean isSymmetric(TreeNode root) {
        if(root == null) return true;

        // Queue<TreeNode> q1 = new LinkedList<>();
        // Queue<TreeNode> q2 = new LinkedList<>();

        // q1.add(root.left);
        // q2.add(root.right);
        // while(!q1.isEmpty() && !q2.isEmpty()){
        //     TreeNode queue1 = q1.remove();
        //     TreeNode queue2 = q2.remove();


        //     if (queue1 == null && queue2 == null) continue;

        //     if(queue1 == null || queue2 == null || queue1.val != queue2.val){
        //         return false;
        //     }
        //     q1.add(queue1.left);
        //     q1.add(queue1.right);
        //     q2.add(queue2.right);
        //     q2.add(queue2.left);
            
        // }


       return checksymmetric(root.left, root.right);
    }
    boolean checksymmetric(TreeNode n1, TreeNode n2){
        if(n1 == null && n2 == null) return true;
        if(n1 == null || n2 == null) return false;
        if(n1.val != n2.val) return false;

        return checksymmetric(n1.left,n2.right) && checksymmetric(n1.right, n2.left);
    }
}