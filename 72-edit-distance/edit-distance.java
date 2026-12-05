/*
 * Edit Distance
 * Pattern : Dynamic Programming
 * Approach: dp[i][j] is the edit distance between the first i and j
 *           characters: copy the diagonal on a match, otherwise 1 +
 *           min(replace, delete, insert). Two rolling rows keep memory linear.
 * Time    : O(m*n)
 * Space   : O(n)
 */
class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[] prev = new int[n + 1], cur = new int[n + 1];
        for (int j = 0; j <= n; j++) prev[j] = j;
        for (int i = 1; i <= m; i++) {
            cur[0] = i;
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) cur[j] = prev[j - 1];
                else cur[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], cur[j - 1]));
            }
            int[] tmp = prev; prev = cur; cur = tmp;
        }
        return prev[n];
    }
}