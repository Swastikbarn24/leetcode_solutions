/*
url : https://leetcode.com/problems/game-of-life/

Approach: In-Place State Encoding

The goal is to update the board according to the Game of Life rules while using O(1) auxiliary space.
Instead of creating a separate matrix to store the next generation, we encode the current and next states using additional values.

State Encoding

Value                  Meaning

0                  Currently dead, remains dead
1                  Currently alive, remains alive
2                  Currently dead, becomes alive
3                  Currently alive, becomes dead

Algorithm

Traverse every cell and count its eight neighbours using direction arrays.
Apply the Game of Life rules:
A dead cell with exactly three live neighbours becomes alive (0 → 2).
A live cell with fewer than two or more than three live neighbours dies (1 → 3).
All other cells retain their current state.

During neighbour counting, treat both 1 and 3 as originally alive, because 3 represents a cell that was alive before the update.

After processing all cells, make a second pass to convert 2 → 1 and 3 → 0.

Let m be the number of rows and n be the number of columns.

Time Complexity: O(m × n)
Each cell is processed twice, and each call to helper() checks exactly eight possible neighbours. These are constant-time operations per cell.

Auxiliary Space Complexity: O(1)
The board is modified in place. The direction arrays have a fixed size of eight, independent of the board dimensions.

*/

class Solution {
    int m, n;

    public void gameOfLife(int[][] board) {
        m = board.length;
        n = board[0].length;

        // First pass: determine each cell's next state
        // without losing its original state.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Count live neighbours using the original board states.
                int live = helper(board, i, j);

                // Dead cell with exactly 3 live neighbours becomes alive.
                if (board[i][j] == 0 && live == 3) {
                    board[i][j] = 2; // 0 -> 1
                }

                // Live cell with fewer than 2 or more than 3
                // live neighbours dies.
                else if (board[i][j] == 1 && (live < 2 || live > 3)) {
                    board[i][j] = 3; // 1 -> 0
                }
            }
        }

        // Second pass: convert temporary states to final states.
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == 2) {
                    board[i][j] = 1; // Cell becomes alive
                } else if (board[i][j] == 3) {
                    board[i][j] = 0; // Cell becomes dead
                }
            }
        }
    }

    int helper(int[][] board, int i, int j) {
        // Direction offsets for all 8 neighbouring cells.
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        int live = 0;

        // Check all 8 neighbours.
        for (int k = 0; k < 8; k++) {
            int r = i + dr[k];
            int c = j + dc[k];

            // Ensure the neighbour lies within the board.
            // States 1 and 3 were originally alive.
            if (r >= 0 && r < m && c >= 0 && c < n
                    && (board[r][c] == 1 || board[r][c] == 3)) {
                live++;
            }
        }

        return live;
    }
}
