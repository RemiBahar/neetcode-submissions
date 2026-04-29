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
        // Get list size
        int size = 0;
        ListNode current = head;

        while(current != null){
            size++;
            current = current.next;
        }

        // Remove node
        int targetIndex = size - n;
        ListNode previous = null;
        current = head;
        int index = 0;

        while(current != null && index <= targetIndex){
            if(index == targetIndex && previous == null){
                // Remove head node
                ListNode nextNode = current.next;
                head.next = null;
                head = nextNode;
            } else if(index == targetIndex && current.next == null){
                // Remove tail node
                previous.next = null;
            } else if(index == targetIndex){
                // Remove node between two nodes
                previous.next = current.next;
            }

            // Update loop variables
            index++;
            previous = current;
            current = current.next;
        }

        return head;
    }
}
