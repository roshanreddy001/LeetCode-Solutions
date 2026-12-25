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
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode dummy = new ListNode(Integer.MIN_VALUE);
        dummy.next = head;

        ListNode a = dummy;
        ListNode b = dummy.next;
        while (b != null) {
            if (a.val > b.val) {
                ListNode temp = dummy;
                while (temp.next.val <= b.val) {
                    temp = temp.next;
                }

                ListNode next = b.next;
                ListNode insertPosition = temp.next;

                a.next = next;
                b.next = insertPosition;
                temp.next = b;
                b = next;
            } else {
                a = b;
                b = b.next;
            }
        }
        return dummy.next;
    }
}
