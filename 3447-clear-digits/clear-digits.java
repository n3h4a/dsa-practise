/*
 * Clear Digits
 * Pattern : Stack
 * Approach: Use a StringBuilder as a stack: push letters, and each digit pops
 *           the closest letter to its left.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public String clearDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) sb.deleteCharAt(sb.length() - 1);  // removes closest non-digit to the left
            else sb.append(c);
        }
        return sb.toString();
    }
}