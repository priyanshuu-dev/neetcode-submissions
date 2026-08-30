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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy =new ListNode(0);
        dummy.next=head;

        ListNode curr=head;
        int len=1;
        while(curr != null){
            curr=curr.next;
            len+=1;

        }

        int steps=len-n-1;

        ListNode cur=dummy;
        while (steps !=0){
            cur=cur.next;
            steps-=1;
        }
        cur.next=cur.next.next;


        return dummy.next;

    }
}
