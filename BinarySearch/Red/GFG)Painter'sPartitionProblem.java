/*
url : https://www.geeksforgeeks.org/problems/the-painters-partition-problem1535/1

Approach: Binary Search on Answer (Minimize the Maximum Time)
We need to distribute N boards among K painters such that:
- Each painter gets contiguous boards.
- Each painter paints at the same speed.
- We need to minimize the maximum time taken by any painter.
1. Identify the search space
- Minimum possible time (lo): Maximum board length, because at least one painter must paint the largest board.
- Maximum possible time (hi): Sum of all board lengths, when one painter paints all boards.
2. Binary Search on Answer

For every mid, assume it is the maximum time allowed for a painter.

Use a greedy approach to calculate the minimum number of painters required:
- Traverse the boards and keep adding their lengths.
- If adding a board exceeds mid, assign that board to a new painter.
- Count the painters required.
3. Decide the search direction
- If painters required <= k, the current time is feasible. Store it and try a smaller time (hi = mid - 1).
- If painters required > k, the time is insufficient. Increase the limit (lo = mid + 1).

Complexity Analysis
Let:
- N = Number of boards.
- S = Sum of all board lengths.
- M = Maximum board length.
Operation	Complexity
Finding search space	O(N)
One helper() call	O(N)
Binary search iterations	O(log(S - M + 1))

Time Complexity:
O(Nlog(S-M+1))

Space Complexity:
O(1)

Pattern to Remember
Binary Search on Answer → Minimize the Maximum → Greedy Feasibility Check.

This is the same pattern as Split Array Largest Sum. The only difference is the problem context: instead of splitting an array among k subarrays, we distribute boards among k painters.
*/

class Solution {
    public int minTime(int[] arr, int k) {

        // Search space: [maximum board length, total length]
        int lo = Integer.MIN_VALUE;
        int hi = 0;

        for (int num : arr) {
            lo = Math.max(lo, num);
            hi += num;
        }

        int ans = lo;

        // Binary search on the maximum time allowed
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            // Check minimum painters required for this time limit
            if (helper(arr, mid, k) <= k) {
                ans = mid;       // Valid answer, try minimizing it
                hi = mid - 1;
            } else {
                lo = mid + 1;    // Not enough time, increase the limit
            }
        }

        return ans;
    }

    int helper(int ar[], int maxTime, int k) {
        int c = 0;
        int sum = 0;
        int i = 0;

        // Greedily assign contiguous boards to each painter
        while (i < ar.length) {
            sum += ar[i];

            if (sum > maxTime) {
                c++;           // Assign boards to the next painter
                sum = 0;

                if (c > k)
                    return c;

                continue;      // Reconsider the current board
            }

            i++;
        }

        // Count the last painter
        if (sum <= maxTime)
            c++;

        return c;
    }
}
