/*
 * Minimum Number of Vertices to Reach All Nodes
 * Pattern : Graph (in-degree)
 * Approach: A node with no incoming edge cannot be reached from any other
 *           node, so the answer is exactly the nodes with in-degree 0.
 * Time    : O(n + e)
 * Space   : O(n)
 */
class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        boolean[] hasIncoming = new boolean[n];
        for (List<Integer> e : edges) hasIncoming[e.get(1)] = true;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++)
            if (!hasIncoming[i]) res.add(i);  // nodes nobody can reach must be in the set
        return res;
    }
}