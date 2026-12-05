/*
 * Convert Binary Number in a Linked List to Integer
 * Pattern : Linked List
 * Approach: Walk the list and build the number as num = num * 2 + bit.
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
    public int getDecimalValue(ListNode head) {
        int num = 0;
        for (ListNode cur = head; cur != null; cur = cur.next) num = num * 2 + cur.val;
        return num;
    }
}