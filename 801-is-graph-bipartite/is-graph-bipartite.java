/*
 * Is Graph Bipartite?
 * Pattern : Graph BFS (two-colouring)
 * Approach: BFS each component, giving neighbours the opposite colour; an edge
 *           between two nodes of the same colour means the graph is not
 *           bipartite.
 * Time    : O(V + E)
 * Space   : O(V)
 */
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];  // 0 = uncolored, 1 / -1 = the two sides
        for (int s = 0; s < n; s++) {
            if (color[s] != 0) continue;
            color[s] = 1;
            Queue<Integer> q = new ArrayDeque<>();
            q.add(s);
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : graph[u]) {
                    if (color[v] == color[u]) return false;
                    if (color[v] == 0) { color[v] = -color[u]; q.add(v); }
                }
            }
        }
        return true;
    }
}