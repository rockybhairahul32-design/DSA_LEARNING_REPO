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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {
            // Check if current value has duplicates
            if (curr.next != null && curr.val == curr.next.val) {
                // Skip all nodes with the same value
                while (curr.next != null && curr.val == curr.next.val) {
                    curr = curr.next;
                }
                // Bypass the entire duplicate block
                prev.next = curr.next;
            } else {
                // Current node is distinct, advance prev
                prev = prev.next;
            }
            curr = curr.next;
        }

        return dummy.next;
    }
}