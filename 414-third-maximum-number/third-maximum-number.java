/*
 * Third Maximum Number
 * Pattern : Array (single pass)
 * Approach: Track the three largest distinct values in one pass, using long
 *           sentinels so Integer.MIN_VALUE can be a real value.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int thirdMax(int[] nums) {
        long first = Long.MIN_VALUE, second = Long.MIN_VALUE, third = Long.MIN_VALUE;
        for (int x : nums) {
            if (x == first || x == second || x == third) continue;  // distinct values only
            if (x > first) { third = second; second = first; first = x; }
            else if (x > second) { third = second; second = x; }
            else if (x > third) third = x;
        }
        return third == Long.MIN_VALUE ? (int) first : (int) third;
    }
}