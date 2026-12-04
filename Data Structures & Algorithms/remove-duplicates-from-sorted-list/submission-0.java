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
    public ListNode deleteDuplicates(ListNode head) {
        
        if (head == null){
            return null;
        }
        ListNode i = head;
        ListNode j = head.next;
        
        while (j != null) {
            while (j.next != null && j.val == i.val) {
            j = j.next;
            }

            if (j.next == null && j.val == i.val) {
                i.next = null;
                return head;
            }

            i.next = j;
            i = j;
            j = j.next;
        }

    return head;
}
}

