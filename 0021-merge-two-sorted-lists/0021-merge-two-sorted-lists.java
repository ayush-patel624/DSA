
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null) return list2;
        if(list2 == null) return list1;

        ListNode head = null;
        ListNode temp = null;

        while(list1 != null && list2 != null) {
            if(list1.val <= list2.val) {
                if(head == null) {
                    head = list1;
                    temp = head;
                } else {
                    temp.next = list1;
                    temp = temp.next;
                }
                list1 = list1.next;
            } else {
                if(head == null) {
                    head = list2;
                    temp = head;
                } else {
                    temp.next = list2;
                    temp = temp.next;
                }
                list2 = list2.next;
            }
        }

        if(list1 != null) temp.next = list1;
        else temp.next = list2;

        return head;
    }
}
