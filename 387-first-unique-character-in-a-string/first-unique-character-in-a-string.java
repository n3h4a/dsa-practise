/*
 * First Unique Character in a String
 * Pattern : Counting
 * Approach: Count each letter, then return the first index whose letter
 *           appears once.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int firstUniqChar(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;
        for (int i = 0; i < s.length(); i++)
            if (count[s.charAt(i) - 'a'] == 1) return i;
        return -1;
    }
}