/*
url : https://leetcode.com/problems/set-matrix-zeroes/description/
label : Yellow

Brute Force Approach
Idea

For every 0 in the matrix:

Make its complete row 0.
Make its complete column 0.

The problem is that while doing this, we create new zeroes. If we continue checking the modified matrix, those new zeroes will also be treated as original zeroes and will incorrectly affect more rows and columns.

Therefore, we need to keep the original matrix unchanged while finding the zeroes.

One simple brute-force solution is to make a copy of the matrix and use that copy to identify the original zeroes.

Complexity
Time: O(m × n × (m + n))
Space: O(m × n)
Better Approach
Idea

We don't actually need to copy the whole matrix.

We only need to remember:

Which rows contain a zero.
Which columns contain a zero.

So create:

row[] → stores whether a row contains 0
col[] → stores whether a column contains 0
Steps

Step 1: Traverse the matrix.

Whenever:

matrix[i][j] == 0

mark:

row[i] = true
col[j] = true

Step 2: Traverse the matrix again.

If:

row[i] == true OR col[j] == true

make:

matrix[i][j] = 0

This avoids the problem of newly created zeroes because we finish finding all the original zeroes before modifying the matrix.

Complexity
Time: O(m × n)
Space: O(m + n)
Optimal Approach — O(1) Extra Space
Main Idea

The Better approach uses two separate arrays:

row[] → row information
col[] → column information

We can remove these arrays by using the matrix itself to store this information.

We use:

First column → stores row information
First row    → stores column information

So, if we find:

matrix[i][j] == 0

we mark:

matrix[i][0] = 0    // Row i should become zero
matrix[0][j] = 0    // Column j should become zero
Why do we need firstRowZero and firstColZero?

Because the first row and first column are now being used as markers.

Suppose the original first row contains 0.

If we start using the first row for column markers, we can no longer tell whether its zeroes were original zeroes or markers.

Therefore, we first remember:

firstRowZero
firstColZero

Then we can safely use the first row and first column as marker storage.

Order of operations
1. Check original first row
2. Check original first column

3. Use first row + first column as markers

4. Set marked cells to zero

5. Finally handle first row

6. Finally handle first column
Complexity
Time: O(m × n)
Space: O(1)
*/

class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        // Store whether the original first row contains 0.
        // We need this because the first row will be used as a marker.
        boolean firstRowZero = false;

        // Store whether the original first column contains 0.
        // We need this because the first column will be used as a marker.
        boolean firstColZero = false;

        // Check if the original first row contains 0.
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRowZero = true;
                break;
            }
        }

        // Check if the original first column contains 0.
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstColZero = true;
                break;
            }
        }

        // Use the first row and first column as markers.
        // matrix[i][0] = 0 means row i has to become zero.
        // matrix[0][j] = 0 means column j has to become zero.
        //
        // Start from 1 because the first row and first column
        // are being used for storing these markers.
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {

                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0; // Mark the row
                    matrix[0][j] = 0; // Mark the column
                }
            }
        }

        // Use the markers to set required cells to 0.
        // If the first cell of a row is 0, that row becomes zero.
        // If the first cell of a column is 0, that column becomes zero.
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {

                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // If the original first row contained 0,
        // make the complete first row zero.
        if (firstRowZero) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

        // If the original first column contained 0,
        // make the complete first column zero.
        if (firstColZero) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}
