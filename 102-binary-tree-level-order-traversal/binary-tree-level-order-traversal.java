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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> lvlordr = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if(root == null) return lvlordr;

        queue.add(root);
        while(!queue.isEmpty()){
            int levelsize = queue.size();
            List<Integer> currval = new ArrayList<>();
           for(int i=0; i<levelsize; i++){
                TreeNode curr = queue.remove();
               
                currval.add(curr.val);

                if(curr.left != null){
                    queue.add(curr.left);
                }
                if(curr.right != null){
                    queue.add(curr.right);
                }
           }
            lvlordr.add(currval);
        }
        return lvlordr;
    }
}