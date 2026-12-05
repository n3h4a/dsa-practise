/*
 * Range Sum Query - Immutable
 * Pattern : Prefix Sum
 * Approach: Precompute prefix sums so any range sum is prefix[right + 1] -
 *           prefix[left].
 * Time    : O(n) build, O(1) query
 * Space   : O(n)
 */
class NumArray {

    int[] prefix;

    public NumArray(int[] nums) {

        prefix = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {

        return prefix[right + 1] - prefix[left];

    }
}