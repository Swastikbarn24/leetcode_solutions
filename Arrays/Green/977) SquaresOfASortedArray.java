/*
url : https://leetcode.com/problems/squares-of-a-sorted-array/description/
Approach: Two Pointers — Compare squares at both ends and place the larger square from right to left in the result array.

Time Complexity: O(n)
Space Complexity: O(n) — Output array.*/

class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        // Two pointers at the beginning and end.
        int j = 0, k = n - 1;

        // Fill the result from largest to smallest.
        int i = n - 1;

        while (i >= 0) {
            int n1 = nums[j];
            int n2 = nums[k];

            // The larger absolute value gives the larger square.
            if (n1 * n1 > n2 * n2) {
                ans[i--] = n1 * n1;
                j++;
            } else {
                ans[i--] = n2 * n2;
                k--;
            }
        }

        return ans;
    }
}
