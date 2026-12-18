// Last updated: 12/18/2026, 10:09:06 AM
1class Solution {
2    public boolean isPerfectSquare(int num) {
3        for(int i=1;i<=num/i;i++){
4            if(i*i==num){
5                return true;
6            }
7        }
8        return false;
9    }
10}