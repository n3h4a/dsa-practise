/*
 * Pascal's Triangle II
 * Pattern : Math (combinatorics)
 * Approach: Row n is C(n, 0..n); compute each term from the previous one with
 *           C(n, k+1) = C(n, k) * (n - k) / (k + 1).
 * Time    : O(n)
 * Space   : O(1) extra
 */
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        long val = 1;
        for (int k = 0; k <= rowIndex; k++) {
            row.add((int) val);
            val = val * (rowIndex - k) / (k + 1);  // C(n, k+1) from C(n, k)
        }
        return row;
    }
}