/*
url : https://leetcode.com/problems/maximum-subarray/
Label : Yellow
Used kadanes algorithm for more details see img : 

*/

class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum=Integer.MIN_VALUE;
        int sum=0;
        for(int num:nums)
        {
            sum+=num;
            if(maxSum<sum)
                maxSum=sum;
            if(sum<0)
                sum=0;
        }
        return maxSum;
    }
}
