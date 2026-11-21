/*
url : https://leetcode.com/problems/search-in-rotated-sorted-array-ii/

Approach: Modified Binary Search (Duplicates Allowed)
- Find the middle element and check if it matches the target.
- If nums[lo], nums[mid] and nums[hi] are equal, shrink both boundaries to handle ambiguity caused by duplicates. we have done this because we were unable to know to which half we have to eliminate
- Identify the sorted half of the array.
- Check whether the target belongs to that half and eliminate the other half.
- Repeat until the target is found or the search space becomes empty.
Complexity:
- Time: O(\log n) average, O(n) worst case.
- Space: O(1).
*/


class Solution {
    public boolean search(int[] nums, int target) {
        int n = nums.length;
        int lo = 0, hi = n - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] == target)
                return true;

            // Handle duplicates when sorted half cannot be identified
            if (nums[lo] == nums[mid] && nums[mid] == nums[hi]) {
                lo++;
                hi--;
                continue;
            }

            // Check if the left half is sorted. Here = os for cases like (4,3) and all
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
                if (target > nums[mid] && target <= nums[hi])
                    lo = mid + 1;
                else
                    hi = mid - 1;
            }
        }

        // Target not found
        return false;
    }
}
