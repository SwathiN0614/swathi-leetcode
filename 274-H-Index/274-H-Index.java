// Last updated: 12/17/2026, 9:09:39 AM
1class Solution {
2    public int hIndex(int[] citations) {
3        Arrays.sort(citations);
4        int n=citations.length;
5        for(int i=0;i<n;i++){
6            int h=n-i;
7            if(citations[i]>=h){
8                return h;
9            }
10        }
11        return 0;
12    }
13}