/*
 * Trapping Rain Water
 * Pattern : Two Pointers
 * Approach: Move the pointer on the lower side inward. Water above it is
 *           bounded by that side's running maximum, because the other side is
 *           known to be at least as tall.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int trap(int[] height) {
        int l = 0, r = height.length - 1, leftMax = 0, rightMax = 0, water = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                leftMax = Math.max(leftMax, height[l]);
                water += leftMax - height[l];
                l++;
            } else {
                rightMax = Math.max(rightMax, height[r]);
                water += rightMax - height[r];
                r--;
            }
        }
        return water;
    }
}