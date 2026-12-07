// Last updated: 12/7/2026, 11:21:59 AM
1class Solution {
2    public int fib(int n) {
3       
4         int a=0,b=1;
5         if(n==0){
6            return 0;
7
8         }
9            for(int i=2;i<=n;i++){
10           int c=a+b;
11            a=b;
12            b=c;
13
14         }
15         return b;
16    }
17}