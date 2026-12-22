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
    public ListNode swapPairs(ListNode head) {
        if(head == null) {
            return null;
        }
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode temp = head;
        while(temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }
        int i=0, j=i+1;
        while(i<arr.size() && j<arr.size()) {
            int t = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, t);
            i+=2;
            j+=2;
        }
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for(int num : arr) {
            curr.next = new ListNode(num);
            curr = curr.next;
        }
        return dummy.next;
    }
}