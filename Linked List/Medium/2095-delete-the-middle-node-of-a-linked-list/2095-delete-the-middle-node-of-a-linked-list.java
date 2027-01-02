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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null||head.next==null){
            return null;
        }
        ListNode a=head;
        ListNode b=head;
        ListNode headsave=head;
        while(b!=null&&b.next!=null){
            headsave=a;
            a=a.next;
            b=b.next.next;
        }
        headsave.next=a.next;
        System.out.println(a.val);
        return head;
    }
}
