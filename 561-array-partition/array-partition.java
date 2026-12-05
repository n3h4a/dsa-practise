/*
 * Array Partition
 * Pattern : Greedy (Sorting)
 * Approach: After sorting, pairing neighbours wastes the least; the answer is
 *           the sum of every other element.
 * Time    : O(n log n)
 * Space   : O(1) extra
 */
class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int sum = 0;
        for (int i = 0; i < nums.length; i += 2) sum += nums[i];  // pair neighbors after sorting
        return sum;
    }
}