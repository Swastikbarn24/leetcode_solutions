/*
url = https://leetcode.com/problems/spiral-matrix/description/
label : Yellow

Approach

Use four boundaries to represent the current layer of the matrix:

top → first row of the current layer
bottom → last row of the current layer
left → first column of the current layer
right → last column of the current layer

For each layer, traverse in this order:

1. Left → Right       → top row
2. Top → Bottom       → right column
3. Right → Left       → bottom row
4. Bottom → Top       → left column

After completing one layer, shrink the boundaries:

top++
right--
bottom--
left++
Why the if conditions?

When only one row or one column remains, some traversal directions would visit elements that have already been added.

For example:

if (top <= bottom)

ensures that the row still exists before traversing it.

Similarly:

if (left <= right)

ensures that the column still exists.

These checks prevent duplicate elements in cases like a single row, single column, or the final inner layer.

Complexity
Time: O(m × n) — every matrix element is visited once.
Auxiliary Space: O(1)
Output Space: O(m × n) for the ans list.
*/

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        // Define the four boundaries of the current layer
        int top = 0;
        int right = matrix[0].length - 1;
        int bottom = matrix.length - 1;
        int left = 0;

        int i = 0;

        List<Integer> ans = new ArrayList<>();

        // Continue while there is at least one row and one column remaining
        while (left <= right && top <= bottom) {

            // 1. Traverse from left to right along the top row
            if (top <= bottom) {

                while (i <= right) {
                    ans.add(matrix[top][i]);
                    i++;
                }
            }

            // Move top boundary down for the next layer
            top++;
            i = top;


            // 2. Traverse from top to bottom along the right column
            if (left <= right) {

                while (i <= bottom) {
                    ans.add(matrix[i][right]);
                    i++;
                }
            }

            // Move right boundary left for the next layer
            right--;
            i = right;


            // 3. Traverse from right to left along the bottom row
            if (top <= bottom) {

                while (i >= left) {
                    ans.add(matrix[bottom][i]);
                    i--;
                }
            }

            // Move bottom boundary up for the next layer
            bottom--;
            i = bottom;


            // 4. Traverse from bottom to top along the left column
            if (left <= right) {

                while (i >= top) {
                    ans.add(matrix[i][left]);
                    i--;
                }
            }

            // Move left boundary right for the next layer
            left++;
            i = left;
        }

        return ans;
    }
}
