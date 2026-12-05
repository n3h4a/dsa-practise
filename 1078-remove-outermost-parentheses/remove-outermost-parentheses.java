/*
 * Remove Outermost Parentheses
 * Pattern : Stack
 * Approach: Track nesting depth as a counter instead of a stack; skip a '('
 *           that opens depth 1 and a ')' that closes it.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder();
        int depth = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (depth > 0) sb.append(c);  // skip the outermost '('
                depth++;
            } else {
                depth--;
                if (depth > 0) sb.append(c);  // skip the outermost ')'
            }
        }
        return sb.toString();
    }
}