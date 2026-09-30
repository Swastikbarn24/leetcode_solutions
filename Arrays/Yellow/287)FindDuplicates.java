/*
url : https://leetcode.com/problems/find-the-duplicate-number/description/

Approach

Use a boolean array as a visited/frequency tracker.

ar[i] represents whether the number i + 1 has already appeared.
For every number num, check ar[num - 1].
If it is already true, num is the duplicate.
Otherwise, mark it as visited.
Return the duplicate as soon as it is found.

IMPORTANT  ->  Dont think of cyclic sort because it will give missing number instead of of repeated number
*/

class Solution {
    public int findDuplicate(int[] nums) {

        // Stores whether each number has already appeared
        boolean[] ar = new boolean[nums.length];

        for (int num : nums) {

            // num has already appeared → duplicate found
            if (ar[num - 1])
                return num;

            // Mark num as visited
            ar[num - 1] = true;
        }

        return -1;
    }
}
