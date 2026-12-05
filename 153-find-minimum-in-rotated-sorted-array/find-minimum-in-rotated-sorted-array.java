/*
 * Find Minimum in Rotated Sorted Array
 * Pattern : Binary Search
 * Approach: Compare mid with the right end: if nums[mid] > nums[hi] the
 *           minimum is to the right, otherwise it is at mid or to its left.
 * Time    : O(log n)
 * Space   : O(1)
 */
class Solution {
    public int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] > nums[hi]) lo = mid + 1;  // minimum is to the right of mid
            else hi = mid;
        }
        return nums[lo];
    }
}