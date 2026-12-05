/*
 * Rotate Array
 * Pattern : Array (reversal)
 * Approach: Reverse the whole array, then reverse the first k and the
 *           remaining n - k elements; this rotates in place.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);  // reverse all, then reverse each part
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] a, int l, int r) {
        while (l < r) { int t = a[l]; a[l++] = a[r]; a[r--] = t; }
    }
}