/*
url : https://leetcode.com/problems/maximum-product-subarray/description/

Approach
The product can become negative because of negative numbers. For any segment containing an odd number of negatives, the maximum product can be obtained by removing either the prefix up to the first negative or the suffix after the last negative.
So we scan from both directions:
- prefix → product from the left
- suffix → product from the right
- 0 acts as a boundary, so reset the corresponding product to 1
- Keep the maximum of both
Time: O(n)
Space: O(1)

Key Idea: Since negative numbers can change the sign of the product, a single left-to-right traversal is not enough. We calculate prefix and suffix products simultaneously. This covers both possibilities of removing a negative number from either end. Zeros reset the product because they split the array into independent subarrays.
*/

class Solution {
    public int maxProduct(int[] nums) {
        int prefix = 1, suffix = 1;
        int ans = Integer.MIN_VALUE;
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            // Zero breaks the subarray, so start a new product
            if (prefix == 0)
                prefix = 1;

            if (suffix == 0)
                suffix = 1;

            // Calculate product from both directions
            prefix *= nums[i];
            suffix *= nums[n - i - 1];

            // Maximum product seen so far
            ans = Math.max(ans, Math.max(prefix, suffix));
        }

        return ans;
    }
}
