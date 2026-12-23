// Last updated: 12/23/2026, 12:13:21 PM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode deleteDuplicates(ListNode head) {
13        ListNode dummy=new ListNode(0);
14        dummy.next=head;
15        ListNode prev=dummy;
16        ListNode curr=head;
17        while(curr!=null){
18            if(curr.next!=null&&curr.val==curr.next.val){
19                while(curr.next!=null&&curr.val==curr.next.val){
20                    curr=curr.next;
21                }
22                prev.next=curr.next;
23            }else{
24                prev=prev.next;
25            }
26            curr=curr.next;
27        }
28        return dummy.next;
29    }
30}