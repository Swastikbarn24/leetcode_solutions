/*
url : https://leetcode.com/problems/3sum-closest/description/
label : green

Approach
Sort the array so two pointers can be moved intelligently.
Fix one element nums[i] and use left and right to find the closest 3-number sum.
If the current sum is greater than target, decrease right; otherwise increase left.
Track the sum with the minimum absolute difference from target.
If an exact match is found, it can be returned immediately.

Complexity: O(n²) time, O(1) extra space (excluding sorting's internal space).
*/

class Solution {

    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int n = nums.length;
        int sum = 0;
        int ans = 0;
        int diff;
        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i < n - 2; i++) {

            int n1 = nums[i];
            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                // Calculate the current three-element sum
                sum = n1 + nums[left] + nums[right];

                // Calculate how close the current sum is to target
                diff = Math.abs(sum - target);

                // Update the closest sum found so far
                if (diff < minDiff) {
                    minDiff = diff;
                    ans = sum;
                }

                // Move pointers towards the target
                if (sum > target) {
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    // Exact match found
                    return sum;
                }
            }
        }

        return ans;
    }
}
