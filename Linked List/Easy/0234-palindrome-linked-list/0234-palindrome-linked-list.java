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
    public boolean isPalindrome(ListNode head) {
        if (head == null) {
            return true;
        }
        ListNode a = head;
        ListNode b = head;
        while (b != null && b.next != null) {
            a = a.next;
            b = b.next.next;
        }

        System.out.println(a.val);
        ListNode secondHalf;

        if (b != null) {
            secondHalf = a.next;
        } else {
            secondHalf = a;
        }
        ListNode prev = null;
        ListNode curr = secondHalf;
        //ListNode next = curr.next;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        b = prev;
        a = head;
        while (b != null) {
            if (a.val != b.val) {
                return false;
            }
            a = a.next;
            b = b.next;
        }
        return true;
    }
}
