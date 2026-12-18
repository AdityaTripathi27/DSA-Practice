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

import java.util.*;

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        ArrayList<Integer> list = new ArrayList<>();

        // Step 1: Store linked list elements
        while(head != null) {
            list.add(head.val);
            head = head.next;
        }

        // Step 2: Reverse elements between left and right
        int i = left - 1;
        int j = right - 1;

        while(i < j) {
            int temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);

            i++;
            j--;
        }

        // Step 3: Convert ArrayList into linked list
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        for(int num : list) {
            temp.next = new ListNode(num);
            temp = temp.next;
        }

        return dummy.next;
    }
}
