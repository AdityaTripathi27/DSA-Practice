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
    public ListNode partition(ListNode head, int x) {
        List<Integer> small=new ArrayList<>();
        List<Integer> large=new ArrayList<>();

        while(head!=null)
        {
            if(head.val<x)
            {
                small.add(head.val);
            }
            else
            {
                large.add(head.val);
            }
            head=head.next;
        }
        small.addAll(large);
        ListNode dummy=new ListNode(0);
        ListNode temp=dummy;

        for(int num: small)
        {
            temp.next=new ListNode(num);
            temp=temp.next;
        }
        return dummy.next;
    }
}