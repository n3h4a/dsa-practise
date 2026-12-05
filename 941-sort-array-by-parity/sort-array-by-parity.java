/*
 * Sort Array By Parity
 * Pattern : Two Pointers
 * Approach: Move pointers inward from both ends and swap when an odd number is
 *           on the left and an even one on the right.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            if (nums[l] % 2 == 0) l++;
            else if (nums[r] % 2 == 1) r--;
            else { int t = nums[l]; nums[l] = nums[r]; nums[r] = t; }
        }
        return nums;
    }
}