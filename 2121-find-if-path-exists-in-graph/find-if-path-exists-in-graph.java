/*
 * Find if Path Exists in Graph
 * Pattern : Union-Find
 * Approach: Union the endpoints of every edge (with path halving); a path
 *           exists if source and destination share a root.
 * Time    : O(E * α(n))
 * Space   : O(n)
 */
class Solution {
    private int[] parent;

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] e : edges) parent[find(e[0])] = find(e[1]);  // union-find
        return find(source) == find(destination);
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}