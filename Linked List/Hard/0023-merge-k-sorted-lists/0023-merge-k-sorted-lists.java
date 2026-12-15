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
    public ListNode mergeKLists(ListNode[] lists) {
        ArrayList<Integer> al=new ArrayList();
        ListNode dummy =new ListNode(0);
        ListNode temp=dummy;
        for(int i =0;i<lists.length;i++){
            ListNode curr=lists[i];
            while(curr!=null){
                al.add(curr.val);
                curr = curr.next;
            }
        }
        Collections.sort(al);
        for(int i:al){
            ListNode newnode=new ListNode(i);
            temp.next=newnode;
            temp=temp.next;
        }
        return dummy.next;
    }
}
