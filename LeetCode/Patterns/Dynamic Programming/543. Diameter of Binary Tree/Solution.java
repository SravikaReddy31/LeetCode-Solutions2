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
    int max = 0;
    public int maxDepth(TreeNode root) {
        if(root == null) {
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        if(left+right > max) {
            max = right+left;
        }
        return 1+Math.max(left, right);
    } 
    /* void pre(TreeNode root) {
        if(root == null) return;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        pre(root.left);
        pre(root.right);
    } */
    public int diameterOfBinaryTree(TreeNode root) {
        maxDepth(root);
        return max;
    }
}