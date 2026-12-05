/*
 * Implement Queue using Stacks
 * Pattern : Design (Stack)
 * Approach: Push onto an input stack; when the output stack is empty, move
 *           everything over, which reverses the order. Each element moves
 *           once.
 * Time    : amortized O(1)
 * Space   : O(n)
 */
class MyQueue {
    private final Deque<Integer> in = new ArrayDeque<>(), out = new ArrayDeque<>();

    public MyQueue() {}

    public void push(int x) { in.push(x); }

    public int pop() { peek(); return out.pop(); }

    public int peek() {
        if (out.isEmpty())
            while (!in.isEmpty()) out.push(in.pop());  // reverse order once; amortized O(1)
        return out.peek();
    }

    public boolean empty() { return in.isEmpty() && out.isEmpty(); }
}
/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */