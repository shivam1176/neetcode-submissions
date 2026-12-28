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
    List<Integer>res = new ArrayList<>();
    public List<Integer> postorderTraversal(TreeNode root) {
         post(root);
        return res;
        
    }
    private void post(TreeNode node){
        if(node==null){
            return ;
        }
        
        post(node.left);
        post(node.right);
        res.add(node.val);

    }
}

     
