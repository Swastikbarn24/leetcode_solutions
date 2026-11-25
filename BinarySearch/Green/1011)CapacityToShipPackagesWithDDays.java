/*
url : https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
*/

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int hi=0,lo=Integer.MIN_VALUE;
        for(int w:weights)
        {
            hi+=w;
            lo=Math.max(lo,w);
        }
        int ans=0;
        while(lo<=hi)
        {
            int mid=lo+(hi-lo)/2;
            if(isValid(weights,days,mid))
            {
                ans=mid;
                hi=mid-1;
            }
            else
                lo=mid+1;
        }
        return ans;
    }

    private boolean isValid(int[] weights,int days,int capacity)
    {
        int c=1,sum=0;//dont use from c=0
        for(int weight:weights)
        {
            if(sum+weight>capacity)
            {
                c++;
                sum=0;
            }
            sum+=weight;
            if(c>days)
                return false;
        }
        return c<=days;
    }
}
