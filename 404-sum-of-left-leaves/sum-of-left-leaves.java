/*
 * Sum of Left Leaves
 * Pattern : Tree DFS
 * Approach: Add a left child's value when it is a leaf; otherwise recurse into
 *           both subtrees.
 * Time    : O(n)
 * Space   : O(h)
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
    public int sumOfLeftLeaves(TreeNode root) {
        if (root == null) return 0;
        int sum = 0;
        TreeNode l = root.left;
        if (l != null && l.left == null && l.right == null) sum += l.val;  // left child is a leaf
        else sum += sumOfLeftLeaves(l);
        return sum + sumOfLeftLeaves(root.right);
    }
}