/*
url : https://leetcode.com/problems/find-peak-element/

 Binary Search is used because we don't need to check every element.
 comparing mid with mid+1 tells us which direction a peak exists.
 This reduces the search space by half in every iteration.

in this mid can be at 3 places,1) before peak,2) at peak, 3) after peak

Case 1: Increasing slope
            nums[mid] < nums[mid+1]
            A peak must exist on the right side.

Case 2: Decreasing slope or local peak
            nums[mid] > nums[mid+1]
            A peak exists at mid or somewhere on the left.

Approach: Binary Search
- Compare the middle element with its next element.
- If the next element is greater, move right.
- Otherwise, move left, including mid.
- Continue until low == high, which represents a peak index.
Complexity
Complexity	Value
Time	\(O(\log n)\)
Space	\(O(1)\)

Important observation: You don't need to compare both neighbours. Comparing nums[mid] and nums[mid+1] is sufficient because the array is guaranteed to have a peak.
*/
class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        int low = 0, high = n - 1, mid;

        while (low < high) {
            mid = low + (high - low) / 2;

            // If the next element is greater, peak lies on the right
            if (nums[mid] < nums[mid + 1])
                low = mid + 1;

            // Otherwise, peak lies at mid or on the left
            else
                high = mid;
        }

        // Both pointers converge at a peak element
        return low;
    }
}
