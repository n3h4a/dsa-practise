/*
 * Number of Students Unable to Eat Lunch
 * Pattern : Counting
 * Approach: Queue order does not matter, only how many students want each
 *           sandwich type. Serve sandwiches from the top; when nobody left
 *           wants the top one, the rest cannot eat.
 * Time    : O(n)
 * Space   : O(1)
 */
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] want = new int[2];
        for (int s : students) want[s]++;
        for (int i = 0; i < sandwiches.length; i++) {
            if (want[sandwiches[i]] == 0) return sandwiches.length - i;  // nobody left wants the top sandwich
            want[sandwiches[i]]--;
        }
        return 0;
    }
}