/*
 * Minimum Depth of Binary Tree
 * Pattern : Tree BFS
 * Approach: BFS level by level; the first leaf reached is the shallowest one,
 *           so stop there.
 * Time    : O(n)
 * Space   : O(w)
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
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        for (int depth = 1; ; depth++) {  // BFS: the first leaf found is the closest
            for (int sz = q.size(); sz > 0; sz--) {
                TreeNode node = q.poll();
                if (node.left == null && node.right == null) return depth;
                if (node.left != null) q.add(node.left);
                if (node.right != null) q.add(node.right);
            }
        }
    }
}