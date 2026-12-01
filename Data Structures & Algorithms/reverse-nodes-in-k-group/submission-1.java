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
        List<List<Integer>> nodes = getNodes(head, k);

        ListNode result = new ListNode(-1);
        ListNode dummy = result;
        for(int i = 0; i < nodes.size(); i++) {

            List<Integer> level = nodes.get(i);
            for(int j = 0; j < level.size(); j++) {
                dummy.next = new ListNode(level.get(j));
                dummy = dummy.next;
            }

        }
        return result.next;
    }

    private List<List<Integer>> getNodes(ListNode head, int k) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> level = new ArrayList<>();
        ListNode tempHead = head;

        int count = 0;

        while(tempHead != null) {

            level.add(tempHead.val);
            tempHead = tempHead.next;
            count += 1;

            if(count == k) {
                Collections.reverse(level);
                result.add(level);
                level = new ArrayList<>();
                count = 0;
            }  
        }
        result.add(level);
        return result;
    }

}
