/*
url : https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/description/

Approach: Modified Binary Search
- DO nums[lo]<=nums[mid]. If sorted then no rotation on that side,means min may be on other side.So take only min element from that side which is lo and move to other side with lo=mid+1
- But if that side is not sorted means rotation is on that side and min element will be on that side only. Here we will include the mid because it is smaller than lo which may be the min ele so compare it with mmin and update the min value.as mid value is compared with min so do hi=mid-1

Complexity:
- Time: O(log n)
- Space: O(1)
Note: This solution assumes distinct elements (LeetCode 153).
*/

class Solution {
    public int findMin(int[] nums) {
        int min=Integer.MAX_VALUE;
        int n=nums.length;
        int lo=0,hi=n-1;
        while(lo<=hi)//using = bcoz in this we are not converging the array to single element. in this we want min element but we dont its value so we need to compare every possible value coming.
        {
            int mid=lo+(hi-lo)/2;
            if(nums[lo]<=nums[mid])//Check whether left side sorted
            {
                min=Math.min(nums[lo],min);
                lo=mid+1;   
            }
            else// means nums[lo]>nums[mid] so mid will also be compared
            {
                min=Math.min(nums[mid],min);
                hi=mid-1;
            }
        }
        return min;
    }
}
