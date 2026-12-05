/*
 * Asteroid Collision
 * Pattern : Stack
 * Approach: Push asteroids onto a stack; a left-moving one destroys smaller
 *           right-movers on top until it is destroyed, ties, or nothing is
 *           left to hit.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int a : asteroids) {
            boolean alive = true;
            while (alive && a < 0 && !stack.isEmpty() && stack.peek() > 0) {
                int top = stack.peek();
                if (top < -a) stack.pop();          // top explodes, keep checking
                else if (top == -a) { stack.pop(); alive = false; }  // both explode
                else alive = false;                 // a explodes
            }
            if (alive) stack.push(a);
        }
        int[] res = new int[stack.size()];
        for (int i = res.length - 1; i >= 0; i--) res[i] = stack.pop();
        return res;
    }
}