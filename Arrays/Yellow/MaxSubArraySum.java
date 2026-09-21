/*

url : https://leetcode.com/problems/maximum-subarray/
Label : Yellow

Used kadanes algorithm for more details see img : https://github.com/Swastikbarn24/leetcode_solutions/blob/3c0221a5a2c26b4358c2df40cfaa77ce96b23163/Pictures/WhatsApp%20Image%202026-09-21%20at%201.35.15%20PM.jpeg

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
