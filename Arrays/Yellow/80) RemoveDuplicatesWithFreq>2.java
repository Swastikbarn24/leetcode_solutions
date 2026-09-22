/*
url: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
Label : Yellow

// Two pointers:
// j → scans the array.
// i → maintains the position for the valid elements.
//
// Compare nums[j] with nums[i-2].
// If different, nums[j] can be added.
//
// Time: O(n)
// Space: O(1)
*/
class Solution {
    public int removeDuplicates(int[] nums) {

        if (nums.length < 3)
            return nums.length;

        int i = 2, j = 2;

        while (j < nums.length) {

            // i points to the next position in the valid array.
            // Compare with i-2 (not j-2) to allow at most 2 duplicates.
            // Similarly, for at most 1 duplicate, we would compare with i-1.
            if (nums[j] != nums[i - 2])
                nums[i++] = nums[j];

            j++;
        }

        return i;
    }
}
