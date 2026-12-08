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
    public ListNode removeNthFromEnd(ListNode head, int n) {
    
        int len=0;
        ListNode temp = head;

        while(temp!=null){
            len+=1;
            temp=temp.next;
        }

        if(len==n) return head.next;

        temp=head;
        int res=1;

        while(res < len-n){
            temp=temp.next;
            res+=1;
        }

        if(temp.next!=null){
            temp.next = temp.next.next;
        }

        return head;
    }
}