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
    public int getDecimalValue(ListNode head) {
        //newValue=oldValue×2+currentBit this is complete this question one iteration
        int sum=0;
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        temp=head;
        while(temp!=null){
            count--;
            sum+=(temp.val*(int)Math.pow(2,count));
            temp=temp.next;
        }  
        return sum;
    }
}
