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
    public ListNode reverseList(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode temp=head;
        ListNode dummy=new ListNode(temp.val);
        while(temp!=null&&temp.next!=null){
            temp=temp.next;
            ListNode newnode=new ListNode(temp.val);
            newnode.next=dummy;
            dummy=newnode;
        }
        head=dummy;
        return head;
    }
}
