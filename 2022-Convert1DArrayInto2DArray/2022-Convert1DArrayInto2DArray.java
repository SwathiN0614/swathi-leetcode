// Last updated: 12/21/2026, 12:14:41 PM
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        if(original.length!=m*n){
4            return new int[0][0];
5        }
6        int[][]result=new int[m][n];
7        int k=0;
8        for(int i=0;i<m;i++){
9            for(int j=0;j<n;j++){
10                result[i][j]=original[k];
11                k++;
12            }
13        }
14        return result;
15    }
16}