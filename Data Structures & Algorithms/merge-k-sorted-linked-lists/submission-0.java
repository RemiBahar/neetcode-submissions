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
        if(lists.length == 0){
            return null;
        }

        ListNode list1 = lists[0];

        for(int listIndex = 1; listIndex < lists.length; listIndex++){
            ListNode list2 = lists[listIndex];

            // Merge 
            ListNode dummy = new ListNode();
            ListNode tail = dummy;

            while(list1 != null && list2 != null){
                if(list1.val < list2.val){
                    tail.next = list1;
                    list1 = list1.next;
                } else {
                    tail.next = list2;
                    list2 = list2.next;
                }

                tail = tail.next;
            }

            if(list1 != null){
                tail.next = list1;
            } else if(list2 != null){
                tail.next = list2;
            }

            list1 = dummy.next;
        }

        return list1;
    }
}
