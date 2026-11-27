/*
url : https://leetcode.com/problems/split-array-largest-sum/description/

Approach: Binary Search on Answer (Minimize the Maximum)
1. Identify the search space

We need to split the array into k non-empty contiguous subarrays while minimizing the maximum subarray sum.
- Minimum possible answer (lo): Maximum element of the array, because every element must belong to some subarray.
- Maximum possible answer (hi): Sum of all elements, when the entire array is treated as one subarray.
2. Binary Search on the answer

For each mid, assume it is the maximum allowed subarray sum.

We use a greedy approach to calculate the minimum number of subarrays required:
- Traverse the array and keep adding elements to the current subarray.
- If adding an element makes the sum exceed mid, start a new subarray.
- Count the number of subarrays required.
3. Decide the search direction
- If the required subarrays are <= k, then mid is a valid answer. Try a smaller maximum sum (hi = mid - 1).
- If the required subarrays are > k, then mid is too small. Increase the limit (lo = mid + 1).
We store the minimum valid answer.

Complexity Analysis
Let:
- N = Number of elements.
- S = Sum of all elements.
- M = Maximum element.
Operation	Complexity
Finding search space	O(N)
One helper() call	O(N)
Binary search iterations	O(log(S - M + 1))

Overall Time Complexity:
\[
\boxed{O(N \times \log(S-M+1))}
\]

Space Complexity:
\[
\boxed{O(1)}
\]

Only constant extra variables are used.

Pattern to remember: Binary Search on Answer → Minimize the Maximum → Greedy feasibility check.

Note: This greedy approach assumes non-negative array elements, as in the original problem constraints.
*/

class Solution {
    public int splitArray(int[] nums, int k) {

        // Search space: [maximum element, total sum]
        int lo = Integer.MIN_VALUE, hi = 0;

        for (int num : nums) {
            lo = Math.max(lo, num);
            hi += num;
        }

        int ans = lo;

        // Binary search on the maximum allowed subarray sum
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            // Find minimum subarrays required for this limit
            int val = helper(nums, mid, k);

            if (val <= k) {
                // Valid answer: try to minimize the maximum sum
                ans = mid;
                hi = mid - 1;
            } else {
                // Too many subarrays: increase the allowed sum
                lo = mid + 1;
            }
        }

        return ans;
    }

    int helper(int[] nums, int maxSum, int k) {
        int sum = 0;
        int c = 0;
        int i = 0;

        // Greedily create subarrays without exceeding maxSum
        while (i < nums.length) {
            sum += nums[i];

            if (sum > maxSum) {
                c++;       // Previous subarray is complete
                sum = 0;   // Start a new subarray

                if (c > k)
                    return c;

                continue;  // Reconsider current element
            }

            i++;
        }

        // Count the last subarray
        if (sum <= maxSum)
            c++;

        return c;
    }
}
