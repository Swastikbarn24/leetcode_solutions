/*
url : https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/description/
*/

class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max=Integer.MIN_VALUE;
        for(int num:nums)
        {
            max=Math.max(max,num);
        }
        int lo=1,hi=max,ans=-1;
        while(lo<=hi)
        {
            int mid=lo+(hi-lo)/2;
            if(isValid(nums,threshold,mid))
            {
                ans=mid;
                hi=mid-1;
            }
            else
                lo=mid+1;
        }
        return ans;
    }
    private boolean isValid(int nums[],int threshold,int divisor)
    {
        int sum=0;
        for(int num:nums)
        {
            if(sum>threshold)
                return false;
            if(num%divisor==0)
                sum+=num/divisor;
            else
                sum+=num/divisor+1;
        }
        return sum<=threshold;
    }
}
