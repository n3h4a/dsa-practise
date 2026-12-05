/*
 * Dota2 Senate
 * Pattern : Greedy (Queue simulation)
 * Approach: Keep a queue of indices for each party. The earlier senator bans
 *           the other and goes back in the queue with index + n for the next
 *           round.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> radiant = new ArrayDeque<>(), dire = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') radiant.add(i);
            else dire.add(i);
        }
        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.poll(), d = dire.poll();
            // the earlier senator bans the other and votes again next round
            if (r < d) radiant.add(r + n);
            else dire.add(d + n);
        }
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
}