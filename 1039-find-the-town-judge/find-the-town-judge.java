/*
 * Find the Town Judge
 * Pattern : Graph (in/out degree)
 * Approach: Score each person as trusted-by minus trusts; the judge is the one
 *           whose score is exactly n - 1.
 * Time    : O(n + t)
 * Space   : O(n)
 */
class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] score = new int[n + 1];  // trusted-by count minus trusts count
        for (int[] t : trust) {
            score[t[0]]--;
            score[t[1]]++;
        }
        for (int i = 1; i <= n; i++)
            if (score[i] == n - 1) return i;
        return -1;
    }
}