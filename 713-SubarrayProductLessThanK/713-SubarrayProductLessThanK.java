// Last updated: 12/16/2026, 2:01:10 PM
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        if(k<=1){
4                
5                return 0;
6            }
7            int l=0;
8            int p=1;
9            int c=0;
10            for(int r=0;r<nums.length;r++){
11                p*=nums[r];
12                while(p>=k){
13                    p/=nums[l];
14                    l++;
15                }
16                c+=r-l+1;
17            }
18           return c;
19        }
20    }
21
22   