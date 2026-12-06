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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode kthNode = head;
        ListNode nextNode = null;
        ListNode prevNode = null;
        ListNode dummyHead = null;

        while (kthNode != null) {
            ListNode h1 = kthNode;
            int i = 1;

            while (i < k && kthNode != null){
            kthNode = kthNode.next;
            i++;
            }
            
            if (kthNode != null){
                nextNode = kthNode.next;
                kthNode.next = null;
                reverse(h1);
            } else if (dummyHead == null) {
                return head;
            } else {
                prevNode.next = h1;
                return dummyHead;
            }
            
            if (dummyHead == null){
                dummyHead = kthNode;
            } else {
                prevNode.next = kthNode;
            }

            prevNode = h1;
            h1 = nextNode;
            kthNode = nextNode;

        }
        return dummyHead;

    }

    public void reverse(ListNode curr){
        ListNode prev = null;

        while(curr != null){
            ListNode currSaved = curr.next;
            curr.next = prev;
            prev = curr;
            curr = currSaved;
        }
    }
}
