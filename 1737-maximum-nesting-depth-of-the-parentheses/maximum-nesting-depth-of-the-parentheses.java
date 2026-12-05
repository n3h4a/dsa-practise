/*
 * Maximum Nesting Depth of the Parentheses
 * Pattern : Stack
 * Approach: Track the current depth with a counter and record the maximum.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int maxDepth(String s) {
        int depth = 0, best = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') best = Math.max(best, ++depth);
            else if (c == ')') depth--;
        }
        return best;
    }
}