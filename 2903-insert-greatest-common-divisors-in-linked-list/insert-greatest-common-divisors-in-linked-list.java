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
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if (head.next == null) return head;

        ListNode temp = head.next;
        ListNode prev = head;

        while (temp != null) {
            int gcd = gcd(prev.val, temp.val);

            ListNode node = new ListNode(gcd);
            prev.next = node;
            node.next = temp;

            prev = temp;
            temp = temp.next;
        }

        return head;
    }
}