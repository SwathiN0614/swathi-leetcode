// Last updated: 12/23/2026, 3:38:41 PM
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
12    public ListNode removeNodes(ListNode head) {
13        if(head==null||head.next==null){
14            return head;
15        }
16        head.next=removeNodes(head.next);
17       if (head.val<head.next.val){
18            return head.next;
19        }
20        return head;
21    }
22}