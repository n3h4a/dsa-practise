/*
 * Length of Last Word
 * Pattern : Strings
 * Approach: Scan from the end: skip trailing spaces, then count characters
 *           until the next space.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1, len = 0;
        while (i >= 0 && s.charAt(i) == ' ') i--;  // skip trailing spaces
        while (i >= 0 && s.charAt(i) != ' ') { len++; i--; }
        return len;
    }
}