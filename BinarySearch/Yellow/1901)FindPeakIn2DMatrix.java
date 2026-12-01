/*
url : https://leetcode.com/problems/find-a-peak-element-ii/description/ 

Approach & ComplexityApproach: 

1)Apply binary search across row indices (0 to m - 1).
2)At mid, find the column index max holding the largest value in row mid.
3)Because mat[mid][max] is already greater than its left and right neighbors (given distinct adjacent elements), you only compare it with the cells directly above and below.
4)If a vertical neighbor is larger, move the search space toward that row; otherwise, you have found a 2D peak.

Time Complexity: O(n log m), where m is the number of rows and n is the number of columns.Space Complexity: O(1) auxiliary space.
*/

class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int lo = 0, hi = m - 1; // Binary search bounds over row indices

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int maxCol = findMax(mat, mid); // Largest element column in current row
            int dir = checkVerticalNeighbors(mat, mid, maxCol);

            if (dir == 0) {
                // Greater than or equal to all 4 neighbors -> peak found
                return new int[]{mid, maxCol};
            } else if (dir == -1) {
                // Top neighbor is larger -> search upper half
                hi = mid - 1;
            } else {
                // Bottom neighbor is larger -> search lower half
                lo = mid + 1;
            }
        }

        // Fallback return; a valid grid always contains at least one peak
        return new int[]{-1, -1};
    }

    // Returns the column index of the maximum element in row `ro`
    private int findMax(int[][] mat, int ro) {
        int maxCol = 0;
        for (int col = 1; col < mat[0].length; col++) {
            if (mat[ro][col] > mat[ro][maxCol]) {
                maxCol = col;
            }
        }
        return maxCol;
    }

    // Returns -1 if top neighbor is larger, +1 if bottom neighbor is larger, or 0 if peak
    private int checkVerticalNeighbors(int[][] mat, int ro, int col) {
        int[] rowOffsets = {-1, 1}; // -1 = up, +1 = down

        for (int offset : rowOffsets) {
            int neighborRow = ro + offset;
            if (neighborRow < 0 || neighborRow >= mat.length) {
                continue; // Skip out-of-bounds rows
            }
            if (mat[ro][col] < mat[neighborRow][col]) {
                return offset;
            }
        }
        return 0;
    }
}
