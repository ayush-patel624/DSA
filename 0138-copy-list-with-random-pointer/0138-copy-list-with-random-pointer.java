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
        HashMap<Node,Node> map = new HashMap<>();
        if(head==null) return null;

        Node temp = head;
        Node res = new Node(head.val);
        Node curr = res;
        temp=head.next;

        map.put(head,res);

        while(temp!=null){
            Node nxt = new Node(temp.val);
            curr.next = nxt;
            curr=curr.next;
            map.put(temp,nxt);
            temp=temp.next;
        }

        temp = head;
        curr=res;

        while(temp!=null){
            curr.random = map.get(temp.random);
            curr=curr.next;
            temp=temp.next;
        }

        return res;
    }
}