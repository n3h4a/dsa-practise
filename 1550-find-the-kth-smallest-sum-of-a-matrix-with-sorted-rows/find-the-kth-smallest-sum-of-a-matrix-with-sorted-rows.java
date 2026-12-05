/*
 * Find the Kth Smallest Sum of a Matrix With Sorted Rows
 * Pattern : Heap / Pruning
 * Approach: Add rows one at a time, combining the current sums with the row's
 *           values and keeping only the k smallest after each row.
 * Time    : O(m * k * n log(k*n))
 * Space   : O(k * n)
 */
class Solution {
    public int kthSmallest(int[][] mat, int k) {
        // keep only the k smallest sums after adding each row
        List<Integer> sums = new ArrayList<>();
        sums.add(0);
        for (int[] row : mat) {
            List<Integer> next = new ArrayList<>();
            for (int s : sums)
                for (int v : row) next.add(s + v);
            Collections.sort(next);
            sums = new ArrayList<>(next.subList(0, Math.min(k, next.size())));
        }
        return sums.get(k - 1);
    }
}