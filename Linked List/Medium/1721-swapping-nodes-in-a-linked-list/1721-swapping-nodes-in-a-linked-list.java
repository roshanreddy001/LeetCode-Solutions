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
    public ListNode swapNodes(ListNode head, int k) {
        if(head==null){
            return head;
        }


        ListNode temp=head;
        ListNode a=null;
        ListNode b=null;


        int count =0;

        while(temp!=null){
            count++;

            if(count==k){
                a=temp;
            }
            temp=temp.next;
        }

        temp=head;
        for(int i =0;i<(count-k);i++){
            temp=temp.next;
        }


        b=temp;
        int q=a.val;
        a.val=b.val;
        b.val=q;
        return head;
    }
}
