/*
url : https://leetcode.com/problems/search-a-2d-matrix-ii/

Approach
Assume the matrix is sorted from left to right in each row and top to bottom in each column.

Start at the top-right corner (row = 0, col = n - 1). This spot has a helpful property:

Everything to its left is smaller.

Everything below it is larger.

At each step, compare the current value with target:

Equal: Return true.

target is smaller: Move left (j--) to find smaller numbers.

target is larger: Move down (i++) to find larger numbers.

Stop if you move past the bottom row or before the first column, and return false.

Time Complexity: O(m + n), where m is the number of rows and n is the number of columns. Each step moves either down or left, so at most m + n steps happen.Space Complexity: O(1), since only a few index variables are used.
*/

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;        // Total number of rows
        int n = matrix[0].length;     // Total number of columns

        // Start at the top-right corner
        int i = 0;
        int j = n - 1;

        // Stay within valid row and column bounds
        while (i < m && j >= 0) {
            int val = matrix[i][j];

            if (val == target) {
                return true;          // Target found
            } else if (target < val) {
                j--;                  // Eliminate current column; move left for smaller values
            } else {
                i++;                  // Eliminate current row; move down for larger values
            }
        }

        return false;                 // Target not found in the matrix
    }
}
