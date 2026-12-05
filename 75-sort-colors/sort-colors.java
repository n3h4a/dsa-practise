/*
 * Sort Colors
 * Pattern : Two Pointers (Dutch National Flag)
 * Approach: Three pointers: low for the next 0, high for the next 2, mid
 *           scans; swap 0s to the front and 2s to the back in a single pass.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;  // Dutch national flag
        while (mid <= high) {
            if (nums[mid] == 0) swap(nums, low++, mid++);
            else if (nums[mid] == 2) swap(nums, mid, high--);
            else mid++;
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}