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
    public static int  gcd(int a,int b){
        if(a%b==0){
            return b;
        }
        return gcd(b,a%b); 
    }
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp=head;
        while(temp.next!=null){
            int num=gcd(temp.val,temp.next.val);
            ListNode newnode=new ListNode(num);
            newnode.next=temp.next;
            temp.next=newnode;
            temp=temp.next.next;
        }
        return head;
    }
}
