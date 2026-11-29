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
    public boolean hasCycle(ListNode head) {
        List<ListNode> li=new ArrayList<>();
        if(head==null || head.next ==null){
            return false;
        }
        while(head!=null){
            if(li.contains(head)){
                return true;
            }
            li.add(head);
            head=head.next;
        }
        return false;
    }
}
