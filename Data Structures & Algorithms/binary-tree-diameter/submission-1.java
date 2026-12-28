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
    int diameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        
     return dia(root);

        
        
    }

    public int dia(TreeNode node){
        if (node == null) {
            return 0;
        }
        int sum = height(node.left)+height(node.right);
         int sub = Math.max(dia(node.left),
                           dia(node.right));
        return Math.max(sum, sub);

    }
    public int height(TreeNode node){
    if(node==null){
        return 0;
    }

        return 1+Math.max(height(node.left),height(node.right));
    }
}
