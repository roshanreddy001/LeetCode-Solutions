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
    public static ListNode reverse(ListNode head){
        if(head==null||head.next==null){
            return head;
        }
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode next=curr.next;

            curr.next=prev;

            prev=curr;
            curr=next;
        }
        return prev;
    }
    public ListNode doubleIt(ListNode head) {
        if(head==null){
            return head;
        }

        ListNode a=reverse(head);
        ListNode b=a;

        ListNode temp=a;

        int carry=0;
        while(a!=null){
            a.val=(a.val*2)+carry;
            carry=a.val/10;
            a.val%=10;

            temp =a;

            a=a.next;
        }

        if(carry>0){
            ListNode newnode=new ListNode(carry);
            temp.next=newnode;
        }

        return reverse(b);
    }
}
