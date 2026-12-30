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
    public ListNode middleNode(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        int count = 0;
        while(slow != null) {
            count++;
            slow = slow.next;
        }
        ListNode slow2 = head;
        while(fast.next != null && fast.next.next != null) {
            slow2 = slow2.next;
            fast = fast.next.next;
        }
        if(count % 2 == 0) {
            return slow2.next;
        }
        return slow2;
    }
}