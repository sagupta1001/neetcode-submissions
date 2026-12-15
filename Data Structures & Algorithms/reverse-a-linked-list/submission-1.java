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
    public ListNode reverseList(ListNode head) {
        // 0 -> 1 -> 2 -> 3
        // 0 -> null
        // null 0 -> 1 -> null

        // 1 -> 0 -> null

        // prev -> null
        // current -> head

        // temp = current
        // current.next = prev
        // prev = temp
        // current = temp.next

        if (head == null) return head;
        if (head.next == null) return head;

        ListNode current = head;
        ListNode prev = null;

        ListNode iter = head;

        while (iter != null) {
            System.out.println("iter " + iter);
            iter = iter.next;
        }
        System.out.println("----");

        while (current != null) {
            ListNode temp = current;
            ListNode tempNext = current.next;
            System.out.println("temp " + temp);
            current.next = prev;
            prev = temp;
            current = tempNext;
            System.out.println("prev " + prev + " " + "current " + current);
        }

        return prev;
    }
}
