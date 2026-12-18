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
    public static ListNode reverse(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static void print(ListNode l1) {
        ListNode temp = l1;
        while (temp != null) {
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
        System.out.println();
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if (l1 == null && l2 == null) {
            return null;
        }
        if (l1 == null)
            return l2;
        if (l2 == null)
            return l1;
        ListNode a = reverse(l1);
        ListNode b = reverse(l2);
        ListNode resultHead = a;
        ListNode adummy = a;

        int carry = 0;
        while (a != null && b != null) {
            a.val += (b.val + carry);
            carry = a.val / 10;
            a.val %= 10;

            adummy = a;

            a = a.next;
            b = b.next;

        }

        if (a != null) {
            while (a != null) {
                a.val += carry;
                carry = a.val / 10;
                a.val %= 10;

                adummy = a;

                a = a.next;
            }
            if (carry > 0) {
                ListNode newnode = new ListNode(carry);
                adummy.next = newnode;
            }
            return reverse(resultHead);
        } else {
            adummy.next = b;
            while (b != null) {
                b.val += carry;
                carry = b.val / 10;
                b.val %= 10;

                adummy = b;

                b = b.next;
            }
            if (carry > 0) {
                ListNode newnode = new ListNode(carry);
                adummy.next = newnode;
            }
        }

        return reverse(resultHead);
    }
}
