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
        
        PriorityQueue<ListNode> heap = new PriorityQueue<>((a,b) -> {
        if (b.val > a.val){
            return -1;
        }
        if (a.val > b.val){
            return 1;
        }
        return 0;

        });

        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null){
                heap.offer(lists[i]);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!(heap.isEmpty())){
            ListNode newNode = heap.poll();

            if (newNode.next != null){
                heap.offer(newNode.next);
            }

            tail.next = newNode;
            tail = tail.next;
        }
        return dummy.next;
    }
}
