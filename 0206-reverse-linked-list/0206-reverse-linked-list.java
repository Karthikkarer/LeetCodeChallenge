class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode Prev=null;
        ListNode curr=head;
        while (curr!=null){
            ListNode next=curr.next;
            curr.next=Prev;
            Prev=curr;
            curr=next; 
        }
        return Prev;
    }
}