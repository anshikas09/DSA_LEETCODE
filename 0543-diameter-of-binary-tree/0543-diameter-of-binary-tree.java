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
 int max=0;
    public int diameterOfBinaryTree(TreeNode root) {
        levels(root);
        return max;
        
    }
    public int levels(TreeNode root){
        if(root==null) return 0;
        int leftc=levels(root.left);
        int rightc=levels(root.right);
        max=Math.max(max,leftc+rightc);
        return Math.max(leftc,rightc)+1;
    }
}