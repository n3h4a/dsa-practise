/*
 * Merge Intervals
 * Pattern : Intervals (Sorting)
 * Approach: Sort by start; extend the last merged interval when the next one
 *           overlaps it, otherwise start a new one.
 * Time    : O(n log n)
 * Space   : O(n)
 */
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();
        for (int[] in : intervals) {
            if (res.isEmpty() || res.get(res.size() - 1)[1] < in[0]) {
                res.add(new int[]{in[0], in[1]});
            } else {
                int[] last = res.get(res.size() - 1);
                last[1] = Math.max(last[1], in[1]);
            }
        }
        return res.toArray(new int[0][]);
    }
}