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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        int length=1;
        ListNode dummy=head;
        while(dummy.next!=null){
            dummy=dummy.next;
            length++;
        }
        k=k%length;
        System.out.println(k);
        for(int i=0;i<k;i++){
            ListNode lh=head;
            ListNode lt=head;
            while(lt.next.next!=null){
                lt=lt.next;
            }
            ListNode temp=lt.next;
            temp.next=head;
            lt.next=null;
            head=temp;
        }
        return head;
    }
}
