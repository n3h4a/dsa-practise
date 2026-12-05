/*
 * Remove Nth Node From End of List
 * Pattern : Linked List + Two Pointers
 * Approach: Move a fast pointer n nodes ahead, then advance both until fast
 *           reaches the end; slow is just before the node to remove. A dummy
 *           head handles removing the first node.
 * Time    : O(n)
 * Space   : O(1)
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head), fast = dummy, slow = dummy;
        for (int i = 0; i < n; i++) fast = fast.next;  // fast is n nodes ahead
        while (fast.next != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;
        return dummy.next;
    }
}