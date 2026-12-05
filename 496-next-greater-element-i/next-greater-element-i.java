/*
 * Next Greater Element I
 * Pattern : Monotonic Stack
 * Approach: Scan nums2 with a decreasing stack; when a larger value arrives it
 *           is the next greater element of everything it pops. Store results
 *           in a map for nums1.
 * Time    : O(m + n)
 * Space   : O(n)
 */
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> next = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int x : nums2) {
            while (!stack.isEmpty() && stack.peek() < x) next.put(stack.pop(), x);
            stack.push(x);
        }
        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) res[i] = next.getOrDefault(nums1[i], -1);
        return res;
    }
}