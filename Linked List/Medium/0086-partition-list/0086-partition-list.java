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
    public ListNode partition(ListNode head, int x) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode g=new ListNode(0);
        ListNode l=new ListNode(0);
        ListNode temp=head;
        ListNode ghead=g;
        ListNode lhead=l;
        while(temp!=null){
            
            if(temp.val<x){
                ListNode dummy=new ListNode(temp.val);
                l.next=dummy;
                l=l.next;
            }else{
                ListNode dummy=new ListNode(temp.val);
                g.next=dummy;
                g=g.next;
            }
            temp=temp.next;
        }
        g.next=null;
        l.next=ghead.next;
        return lhead.next;
    }
}
