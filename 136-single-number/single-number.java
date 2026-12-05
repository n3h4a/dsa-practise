/*
 * Single Number
 * Pattern : Bit Manipulation
 * Approach: XOR all numbers; equal pairs cancel to 0, leaving the single
 *           number.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int singleNumber(int[] nums) {
        int x = 0;
        for (int n : nums) x ^= n;  // pairs cancel out with XOR
        return x;
    }
}