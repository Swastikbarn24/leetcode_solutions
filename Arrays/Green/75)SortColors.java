/*
url : https://leetcode.com/problems/sort-colors/

Approach (Dutch National Flag Algorithm):
1. Maintain three pointers:
   - `i` → boundary for 0s (left side)
   - `k` → current element being checked
   - `j` → boundary for 2s (right side)
2. Traverse while `k <= j`:
   - If `nums[k] == 0` → swap with `nums[i]`, increment both `i` and `k`.
   - If `nums[k] == 2` → swap with `nums[j]`, decrement `j` (do not increment `k` since the swapped element from `j` is unseen).
   - If `nums[k] == 1` → already in the middle, just increment `k`.

Time Complexity  → O(n) (single pass)
Space Complexity → O(1) (in-place)
*/

class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        // i: next position for 0, j: next position for 2, k: current index
        int i = 0, j = n - 1, k = 0;

        while (k <= j) {
            if (nums[k] == 0) {
                // Move 0 to the left region and advance both pointers.
                swap(nums, i, k);
                i++;
            } else if (nums[k] == 2) {
                // Move 2 to the right region; recheck the swapped element at k.
                swap(nums, j, k);
                j--;
                continue;
            }
            // Move forward after handling 0 or skipping 1.
            k++;
        }
    }

    private void swap(int[] nums, int idx1, int idx2) {
        int temp = nums[idx1];
        nums[idx1] = nums[idx2];
        nums[idx2] = temp;
    }
}
