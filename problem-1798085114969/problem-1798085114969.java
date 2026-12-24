// Last updated: 12/24/2026, 9:35:14 AM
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
12    public ListNode mergeNodes(ListNode head) {
13       ListNode dummy=new ListNode(0);
14       ListNode temp=dummy;
15       int sum=0;
16       while(head!=null){
17        if(head.val==0){
18            if(sum!=0){
19                temp.next=new ListNode(sum);
20                temp=temp.next;
21                sum=0;
22            }
23            }else{
24                sum+=head.val;
25            }
26            head=head.next;
27        }
28        return dummy.next;
29       } 
30    }
31