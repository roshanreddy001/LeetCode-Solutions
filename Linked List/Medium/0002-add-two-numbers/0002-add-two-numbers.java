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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if (l1 == null && l2 == null) {
            return l1;
        }
        ListNode a = l1;
        ListNode b = l2;
        int carry = 0;
        ListNode prev = a;
        ListNode atemp = a;
        ListNode btemp = b;

        while (a != null && b != null) {
            a.val = a.val + b.val + carry;
            carry = a.val / 10;
            a.val = a.val % 10;
            atemp = a;
            btemp = b;

            a = a.next;
            b = b.next;
        }
        if (a == null) {
            prev = atemp;
        } else {
            prev = btemp;
        }

        if (a != null) {
            while (a != null) {
                prev = a;
                a.val += carry;
                carry = a.val / 10;
                a.val = a.val % 10;

                a = a.next;
            }
            if (carry == 1) {
                ListNode newnode = new ListNode(1);
                prev.next = newnode;
            }
        }

        else {
            atemp.next = b;
            while (b != null) {
                b.val += carry;
                carry = b.val / 10;
                b.val = b.val % 10;

                prev = b;
                b = b.next;
            }
            if (carry == 1) {
                ListNode newnode = new ListNode(1);
                prev.next = newnode;
            }
        }
        return l1;
    }
}
