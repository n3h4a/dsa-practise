/*
 * Find Pivot Index
 * Pattern : Prefix Sum
 * Approach: With the total sum known, the right sum at i is total - left -
 *           nums[i]; return the first index where the two sides are equal.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for( int i = 0 ; i < n ; i++){
            sum = sum + nums[i];
        }
        int leftsum = 0;
        for( int i = 0 ; i < n ; i++){
        int rightsum = sum - leftsum - nums[i];
        if( leftsum == rightsum){
            return i ;
        }
        leftsum += nums[i];
        }
        return -1;
   }
}