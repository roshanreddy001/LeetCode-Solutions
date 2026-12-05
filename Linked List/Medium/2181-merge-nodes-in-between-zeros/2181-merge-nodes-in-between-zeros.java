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
    public ListNode mergeNodes(ListNode head) {
        ListNode temp=head;
        while(temp!=null&&temp.next!=null){
            ListNode newnode =temp;
            temp=temp.next;
            while(temp.val!=0){
                newnode.val+=temp.val;                    
                temp=temp.next;
            }
            newnode.next=temp.next;
            temp=newnode.next;
        }
 
        return head;
    }
}
