/*
 * Merge Nodes in Between Zeros
 * Pattern : Linked List
 * Approach: Sum values between zeros and append one node per segment to a new
 *           list.
 * Time    : O(n)
 * Space   : O(1) extra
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
    public ListNode mergeNodes(ListNode head) {
        ListNode dummy = new ListNode(0), tail = dummy;
        int sum = 0;
        for (ListNode cur = head.next; cur != null; cur = cur.next) {
            if (cur.val == 0) {
                tail.next = new ListNode(sum);
                tail = tail.next;
                sum = 0;
            } else {
                sum += cur.val;
            }
        }
        return dummy.next;
    }
}