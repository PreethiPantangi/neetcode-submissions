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
        
        if (lists == null || lists.length == 0) {
            return null;
        }
        
        return mergeKListsHelper(lists, 0, lists.length-1);

    }

    private ListNode mergeKListsHelper(ListNode[] lists, int start, int end) {

        if(start == end) {
            return lists[start];
        }

        int mid = start + (end - start)/2;

        ListNode l1 = mergeKListsHelper(lists, start, mid);
        ListNode l2 = mergeKListsHelper(lists, mid+1, end);

        return mergeTwoSortedLists(l1, l2);

    }

    private ListNode mergeTwoSortedLists(ListNode l1, ListNode l2) {

        ListNode result = new ListNode(-1);
        ListNode dummy = result;

        while(l1 != null && l2 != null) {
            if(l1.val < l2.val) {
                dummy.next = new ListNode(l1.val);
                l1 = l1.next;
            } else {
                dummy.next = new ListNode(l2.val);
                l2 = l2.next;
            }
            dummy = dummy.next;
        }

        while(l1 != null) {
            dummy.next = new ListNode(l1.val);
            l1 = l1.next;
            dummy = dummy.next;
        }

        while(l2 != null) {
            dummy.next = new ListNode(l2.val);
            l2 = l2.next;
            dummy = dummy.next;
        }

        return result.next;
    }
}
