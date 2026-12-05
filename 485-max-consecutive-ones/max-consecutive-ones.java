/*
 * Max Consecutive Ones
 * Pattern : Array (single pass)
 * Approach: Count the current run of ones, reset on zero, and keep the longest
 *           run.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int best = 0, cur = 0;
        for (int x : nums) {
            cur = x == 1 ? cur + 1 : 0;
            best = Math.max(best, cur);
        }
        return best;
    }
}