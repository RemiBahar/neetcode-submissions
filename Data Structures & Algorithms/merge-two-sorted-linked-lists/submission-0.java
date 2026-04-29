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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode current1 = list1;
        ListNode current2 = list2;
        ListNode prev1 = null;
        ListNode prev2 = null;

        // Initialize head
        ListNode head = null;

        if(current1 == null && current2 != null){
            return current2;
        } else if(current1 != null && current2 == null){
            return current1;
        } else if(current1 == null && current2 == null){
            return current1;
        } else if(current1.val <= current2.val){
            head = current1;
        } else {
            head = current2;
        }

        // Loop through both lists
        while(current1 != null && current2 != null){
            // Find position in list1 if exists to insert from list2
            while(current1 != null && current2 != null && current1.val <= current2.val){
                prev1 = current1;
                current1 = current1.next;
            }

            if(prev1 != null && current2 != null){
                prev1.next = current2;
            }

            // Find position in list2 to link back to list1
            while(current1 != null && current2 != null && current2.val <= current1.val){
                prev2 = current2;
                current2 = current2.next;
            }

            if(prev2 != null && current1 != null){
                prev2.next = current1;
            }
        }

        // Finish list if only one is exhausted
        if(current1 == null && current2 != null){
            prev1.next = current2;
        } else if(current2 == null && current1 != null){
            prev2.next = current1;
        }

        return head;
    }
}