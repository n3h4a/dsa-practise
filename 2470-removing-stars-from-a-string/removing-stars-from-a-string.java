/*
 * Removing Stars From a String
 * Pattern : Stack
 * Approach: Use a StringBuilder as a stack: push letters, pop on '*'.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '*') sb.deleteCharAt(sb.length() - 1);
            else sb.append(c);
        }
        return sb.toString();
    }
}