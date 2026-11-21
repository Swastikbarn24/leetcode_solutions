/*
url : https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/

Approach: Modified Binary Search
- Compare the middle element with the last element.
- If nums[mid] > nums[hi], the minimum lies in the right half.
- Otherwise, the minimum lies at mid or in the left half.
- Continue narrowing the search space until lo == hi.
Complexity:
- Time: O(log n)
- Space: O(1)
Note: This solution assumes distinct elements (LeetCode 153).
*/

class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        int lo=0,hi=n-1;
        while(lo<hi)//not taking lo<=hi bcoz we wwant to terminate the loop when both lo and hi converges to the single index
        {
            int mid=lo+(hi-lo)/2;
            
            if(nums[mid]>nums[hi])
                lo=mid+1;//we are doind mid+1 instead lo=mid bcoz when it is bigger than the high then it is obvious to not be the min element
            else 
                hi=mid;// we are not doing mid-1 bcoz hi can be the min ele so it cant be skip to check
        }
        return nums[lo]; //both lo and hi points to same element
    }
}
