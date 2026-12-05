/*
 * Intersection of Two Linked Lists
 * Pattern : Linked List + Two Pointers
 * Approach: Each pointer walks its own list and then the other; both cover the
 *           same total length, so they meet at the intersection or both reach
 *           null.
 * Time    : O(m + n)
 * Space   : O(1)
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // each pointer walks A then B (or B then A); they meet at the intersection or both reach null
        ListNode a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }
}