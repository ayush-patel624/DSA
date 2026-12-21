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
    void rev(ListNode left , int k){
        ListNode curr = left;
        ListNode prev = null;


        while(k-- >0){
            ListNode temp = curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode left=head;
        ListNode right=null;
        ListNode prevLeft=null;
        ListNode nextLeft=null;
        ListNode res=null;


        while(true){
            right = left;

            for(int i=0;i<k-1;i++){
                if(right==null) break;
                right=right.next;
            }

            if(right!=null){
                nextLeft=right.next;
                rev(left,k);

                if(prevLeft!=null){
                    prevLeft.next=right;
                }
                if(res==null) res=right;

                prevLeft=left;
                left=nextLeft;
            }else{
                if(prevLeft!=null){
                    prevLeft.next=left;
                }
                if(res==null) res=left;
                break;
            }
        }
        return res;
    }
}