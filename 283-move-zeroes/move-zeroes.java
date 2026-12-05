/*
 * Move Zeroes
 * Pattern : Two Pointers
 * Approach: A write pointer marks the next slot for a non-zero; swap each non-
 *           zero into it, which keeps the order and pushes zeros back.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public void moveZeroes(int[] nums) {
        int pos = 0;  // next slot for a non-zero value
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int t = nums[pos]; nums[pos] = nums[i]; nums[i] = t;
                pos++;
            }
        }
    }
}