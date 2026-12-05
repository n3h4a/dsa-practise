/*
 * Rank Transform of an Array
 * Pattern : Sorting + Hashing
 * Approach: Sort a copy and assign increasing ranks to distinct values in a
 *           map, then look up each original element.
 * Time    : O(n log n)
 * Space   : O(n)
 */
class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        Map<Integer, Integer> rank = new HashMap<>();
        for (int x : sorted) rank.putIfAbsent(x, rank.size() + 1);
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) res[i] = rank.get(arr[i]);
        return res;
    }
}