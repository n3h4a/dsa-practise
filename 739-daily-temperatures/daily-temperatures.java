/*
 * Daily Temperatures
 * Pattern : Monotonic Stack
 * Approach: Keep a stack of indices with decreasing temperatures; a warmer day
 *           pops every colder day and fills in how long each waited.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();  // indices of days waiting for a warmer day
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int j = stack.pop();
                res[j] = i - j;
            }
            stack.push(i);
        }
        return res;
    }
}