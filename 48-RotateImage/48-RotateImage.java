// Last updated: 12/21/2026, 3:02:29 PM
1class Solution {
2    public void rotate(int[][] matrix) {
3       int n=matrix.length;
4       for(int i=0;i<n;i++){
5        for(int j=i+1;j<n;j++){
6            int temp=matrix[i][j];
7            matrix[i][j]=matrix[j][i];
8            matrix[j][i]=temp;
9        }
10       }
11        for(int i=0;i<n;i++){
12            int l=0;
13            int r=n-1;
14            while(l<r){
15                int temp=matrix[i][l];
16                matrix[i][l]=matrix[i][r];
17                matrix[i][r]=temp;
18                l++;
19                r--;
20            }
21        }
22       } 
23    }
24