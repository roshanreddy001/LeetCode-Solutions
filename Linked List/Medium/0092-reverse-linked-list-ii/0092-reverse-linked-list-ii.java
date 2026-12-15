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
    public static void reverse(ListNode head,ListNode tail){
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=tail){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            print(tail,head);
    }
    public static void print(ListNode head,ListNode tail){
        ListNode temp=head;
        while(temp!=tail){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println(temp.val);
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null || head.next == null || left == right){
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode temp=dummy;
        for(int i =1;i<left;i++){
            temp=temp.next;
        }
        ListNode grouphead=temp.next;
        ListNode grouptail=temp.next;
        while(left<right){
            grouptail=grouptail.next;
            left++;
        }
        ListNode temp2=grouptail.next;
       
        reverse(grouphead,grouptail);
        temp.next=grouptail;
        grouphead.next=temp2;
        return dummy.next;
    }
}
