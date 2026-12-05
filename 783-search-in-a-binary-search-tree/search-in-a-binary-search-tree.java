/*
 * Search in a Binary Search Tree
 * Pattern : Binary Search Tree
 * Approach: Walk down from the root, going left or right by comparing with the
 *           target.
 * Time    : O(h)
 * Space   : O(1)
 */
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
    public TreeNode searchBST(TreeNode root, int val) {
        TreeNode cur = root;
        while (cur != null && cur.val != val) cur = val < cur.val ? cur.left : cur.right;
        return cur;
    }
}