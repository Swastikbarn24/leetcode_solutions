/*
url : https://leetcode.com/problems/sqrtx/
*/

class Solution {
    public int mySqrt(int x) {
        if(x<2)
            return x;
        int lo=1,hi=x/2,ans=Integer.MAX_VALUE;
        while(lo<=hi)
        {
            int mid=lo+(hi-lo)/2;
            long res=(long)mid*mid;//due to integer overflow
            if(x==res)//long can be compared with int
                return mid;
            else if(res<x)
            {
                ans=mid;
                lo=mid+1;
            }
            else
                hi=mid-1;
        }
        return ans;
    }
}
