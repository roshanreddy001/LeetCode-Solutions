/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return head;
        }
        HashMap<Node,Node> hm=new HashMap<>();
        Node temp=head;
        while(temp!=null){
            Node dummy=new Node(temp.val);
            hm.put(temp,dummy);
            temp=temp.next;
        }
        temp=head;
        while(temp!=null){
            Node newtemp=hm.get(temp);
            Node nextpoint=hm.get(temp.next);
            Node randompoint=hm.get(temp.random);

            newtemp.next=nextpoint;
            newtemp.random=randompoint;
            temp=temp.next;
        }

        return hm.get(head);
    }
}
