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
    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode temp = head;
        while(temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }
        if(arr.size() == 1) {
            return true;
        }
        int i=0;
        int j = arr.size()-1;
        while(i<=j) {
            if(!arr.get(i).equals(arr.get(j))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}