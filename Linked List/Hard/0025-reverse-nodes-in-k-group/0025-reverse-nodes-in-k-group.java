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
    public ListNode reverse(ListNode head,int k){
        ListNode rev=null;
        for(int i=0;i<k;i++){
            ListNode curr=head.next;
            head.next=rev;
            rev=head;
            head=curr;
        }
        return rev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode newHead=null;
        ListNode newTail=head;
        ListNode temp=head;
        while(temp!=null){
            int c=0;
            ListNode curr=temp;
            while(curr!=null && c<k){
                c++;
                curr=curr.next;
            }
            if(c<k){
                if(newHead==null) return head;
                newTail.next=temp;
                return newHead;
            }
            ListNode rev=reverse(temp,k);
            if(newHead==null){
                newHead=rev;
            }else{
                 newTail.next=rev;
            }
            newTail=temp;
            temp=curr;
        }

        return newHead;
    }
}
