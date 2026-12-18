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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode temp = dummy;

        ListNode grouphead = head;
        ListNode grouptail = dummy;

        while (true) {
            ListNode headbefore = grouptail;

            for (int i = 0; i < k; i++) {
                grouptail = grouptail.next;
                if (grouptail == null) {
                    return dummy.next;
                }
            }

            ListNode tailnext = grouptail.next;

            ListNode prev = null;
            ListNode curr = grouphead;
            while (curr != tailnext) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            headbefore.next = prev;
            grouphead.next = tailnext;

            grouptail = grouphead;
            grouphead = curr;

            temp = grouphead;
        }
    }
}
