/*
 * Simplify Path
 * Pattern : Stack
 * Approach: Split on '/', ignore empty parts and '.', pop on '..', push names,
 *           then join the stack.
 * Time    : O(n)
 * Space   : O(n)
 */
class Solution {
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) {
                if (!stack.isEmpty()) stack.pollLast();
            } else {
                stack.addLast(part);
            }
        }
        return "/" + String.join("/", stack);
    }
}