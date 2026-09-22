/*
url : https://leetcode.com/problems/rearrange-array-elements-by-sign/
label : Yellow
As in this question no. of =Ve= no. of -ve so we know that =ve will be in all even idx and -ve in all -ve idx.But there may be case that they are not equal then we will use brute force that take a -ve ar and a =ve ar and we will segregate -ve ele and =ve ele and then make pairs and remaining will be added to last.

Time Complexity : O(n)
Space Complexity : O(n)
*/


class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int pidx=0,nidx=1,i=0;
        int ans[]=new int[n];
        while(i<n)
        {
            if(nums[i]<0)
            {
                ans[nidx]=nums[i];
                nidx+=2;
            }
            else
            {
                ans[pidx]=nums[i];
                pidx+=2;
            }
            i++;
        }       
        return ans; 
        }
    }
