class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // Rewire pointers to swap first and second
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Advance prev to the end of the swapped pair
            prev = first;
        }

        return dummy.next;
    }
}