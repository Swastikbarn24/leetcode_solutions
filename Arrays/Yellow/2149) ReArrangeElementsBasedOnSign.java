/*
url : https://leetcode.com/problems/rearrange-array-elements-by-sign/
label : Yellow
// Approach:
As in this we know +ve and -ve are in same numbers
// Use separate pointers for positive and negative positions.
// Positive → even indices (0, 2, 4...)
// Negative → odd indices (1, 3, 5...)

But there may be case that they are not equal then we will use brute force that take a -ve ar and a =ve ar and we will segregate -ve ele and =ve ele and then make pairs and remaining will be added to last.

Time Complexity : O(n)
Space Complexity : O(n)
*/


class Solution {
    public int[] rearrangeArray(int[] nums) {

        int n = nums.length;
        int pidx = 0, nidx = 1;
        int[] ans = new int[n];

        for (int num : nums) {

            // Place positive numbers at even indices.
            if (num > 0) {
                ans[pidx] = num;
                pidx += 2;
            }
            // Place negative numbers at odd indices.
            else {
                ans[nidx] = num;
                nidx += 2;
            }
        }

        return ans;
    }
}
