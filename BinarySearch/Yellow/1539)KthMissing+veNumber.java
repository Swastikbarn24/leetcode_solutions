/*
url : https://leetcode.com/problems/kth-missing-positive-number/description/

Approach: Binary Search on Missing Count
1. How to think about the problem
Instead of searching for the missing number directly, calculate how many positive integers are missing before each index.

For an element at index i:
\[
missing(i) = arr[i] - (i+1)
\]

Why?
- Normally, the element at index i should be i + 1 if no numbers were missing.
- The difference tells us how many numbers are missing before that element.
Example:

arr = [2, 3, 4, 7, 11]
Index	Element	Missing count
0	        2	      1
1	        3	      1
2	        4	      1
3	        7	      3
4	        11	    6

We need the first index where:

missing(i) >= k


This is a binary search because the missing count is non-decreasing.
2. How do we get the answer?
Suppose idx is the first index where missing count is at least k.

The kth missing number is:

answer = k + idx


Why? Because idx elements from the array appear before the kth missing number, so we need to move idx positions ahead of k.
*/


class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length;

        // Case 1: kth missing number is after the last array element
        if (k > arr[n - 1] - n) {
            return k + n;
        }

        // Case 2: kth missing number is before the first element
        if (k < arr[0]) {
            return k;
        }

        int lo = 0, hi = n - 1, idx = -1;

        // Find the first index where missing count >= k
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            // Missing numbers before arr[mid]
            int missing = arr[mid] - (mid + 1);

            if (missing >= k) {
                idx = mid;       // Possible answer index
                hi = mid - 1;    // Search for an earlier index
            } else {
                lo = mid + 1;    // Need more missing numbers
            }
        }

        // kth missing number = k + number of elements before it
        return k + idx;
    }
}
