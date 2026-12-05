/*
 * Assign Cookies
 * Pattern : Greedy
 * Approach: Sort both arrays and give each child the smallest cookie that
 *           satisfies them, starting with the least greedy child.
 * Time    : O(n log n + m log m)
 * Space   : O(1) extra
 */
class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int child = 0;
        for (int cookie = 0; cookie < s.length && child < g.length; cookie++)
            if (s[cookie] >= g[child]) child++;  // smallest cookie that satisfies the least greedy child
        return child;
    }
}