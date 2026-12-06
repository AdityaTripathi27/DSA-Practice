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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null)
        {
            return head;
        }

        ArrayList<ListNode> arr=new ArrayList<>();
        ListNode temp=head;

        while(temp!=null)
        {
            arr.add(temp);
            temp=temp.next;
        }

        int n=arr.size();
        k=k%n;
        if(k==0)
        {
            return head;
        }
        int index=n-k;

        for(int i=index;i<n-1;i++)
        {
            arr.get(i).next=arr.get(i+1);
        }
         
        arr.get(n-1).next=head;

        arr.get(index-1).next=null;

        return arr.get(index); 
    }
}