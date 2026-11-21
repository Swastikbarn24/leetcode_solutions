/*
url : https://leetcode.com/problems/search-in-rotated-sorted-array/

Approach: Modified Binary Search
- Identify which half of the rotated array is sorted.
- Check whether the target lies within that half.
- Eliminate the other half and repeat.
- Return -1 if the target is not found.
Complexity:
- Time: O(\log n)
- Space: (O(1)
*/


class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int lo = 0, hi = n - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (target == nums[mid])
                return mid;

            // Check if the left half is sorted. here = is used for cases like (5,4) and all
            if (nums[lo] <= nums[mid]) {

                // Check if target lies in the sorted left half
                if (target >= nums[lo] && target < nums[mid])
                    hi = mid - 1;
                else
                    lo = mid + 1;
            }
            else {
                // Right half is sorted

                // Check if target lies in the sorted right half
                if (target > nums[mid] && target < nums[lo])
                    lo = mid + 1;
                else
                    hi = mid - 1;
            }
        }

        // Target not found
        return -1;
    }
}
