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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        // if (head == null || head.next == null) {
        //     return head;
        // }
        // ListNode dummy = new ListNode(0);
        // dummy.next = head;
        // ListNode temp = dummy;
        // int count = 1;
        // while (temp.next != null) {
        //     int acutalcount = 0;
        //     if (count % 2 != 0) {
        //         for (int i = 0; i < count && temp.next != null; i++) {
        //             temp = temp.next;
        //         }
        //     } else {
        //         ListNode grouphead = temp.next;
        //         ListNode grouptail = temp;
        //         for (int i = 0; i < count && grouptail.next != null; i++) {
        //             grouptail = grouptail.next;
        //             acutalcount++;

        //         }
        //         if (acutalcount % 2 == 0) {
        //             ListNode temp3 = grouptail.next;
        //             ListNode prev = null;
        //             ListNode curr = grouphead;
        //             while (curr != temp3) {
        //                 ListNode next = curr.next;
        //                 curr.next = prev;
        //                 prev = curr;
        //                 curr = next;
        //             }
        //             grouphead.next = temp3;
        //             temp.next = prev;
        //             temp = grouphead;
        //         }
        //     }
        //     count++;
        // }
        // return dummy.next;

        if (head == null || head.next == null) {
            return head;
        }
        int groupcount = 1;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode temp = dummy;

        while (temp.next != null) {
            ListNode grouphead = temp.next;
            ListNode grouptail=temp;
            int count = 0;
            for (int i = 0; i < groupcount && grouptail.next != null; i++) {
                grouptail = grouptail.next;
                count++;
            }
            if (count % 2 == 0) {

                ListNode prev = null;
                ListNode curr = grouphead;
                ListNode nexthead = grouptail.next;

                while (curr != nexthead) {
                    ListNode next = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = next;
                }
                grouphead.next=nexthead;
                temp.next=prev;
                temp=grouphead;

            }else{
                temp=grouptail;
            }
            groupcount++;
        }
        return dummy.next;
    }
}
