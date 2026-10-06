/*
url : https://leetcode.com/problems/find-the-duplicate-number/description/

Approach 1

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

/*
Approach 2 - Floyd's Cycle Detection
Treat the array as a linked list:
- Each index is a node.
- nums[i] tells us the next node.
- Because there is exactly one duplicate, two different indices point to the same value, which creates a cycle.
- Use Floyd's Tortoise and Hare algorithm to find the cycle entrance.
- The cycle entrance is the duplicate number.
Time: O(n)
Space: O(1)
No modification of the array.
*/

class Solution {
    public int findDuplicate(int[] nums) {

        // Phase 1: Find the meeting point inside the cycle
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];           // Move one step
            fast = nums[nums[fast]];     // Move two steps
        } while (slow != fast);

        // Phase 2: Find the entrance of the cycle
        // The entrance represents the duplicate number
        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }
}
