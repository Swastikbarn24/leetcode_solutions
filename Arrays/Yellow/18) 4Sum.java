/*
url : https://leetcode.com/problems/4sum/
label : Yellow

Approach
Sort the array so that duplicates can be skipped and the two-pointer technique can be used.
Fix the first two elements using i and j.
Use left and right pointers for the remaining two elements.
If the sum equals target, store the quadruplet and move both pointers.
If the sum is smaller, move left forward; otherwise move right backward.
Skip duplicate values for i, j, and left to avoid duplicate quadruplets.
Use long for the sum to prevent integer overflow.

Complexity: O(n³) time and O(1) extra space, excluding the output list.
*/

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        int n = nums.length;
        long sum;

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        int i = 0;

        while (i < n - 3) {

            // Skip duplicate values for the first element
            if (i > 0 && nums[i] == nums[i - 1]) {
                i++;
                continue;
            }

            int n1 = nums[i];
            int j = i + 1;

            while (j < n - 2) {

                // Skip duplicate values for the second element
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    j++;
                    continue;
                }

                int n2 = nums[j];

                int left = j + 1;
                int right = n - 1;

                while (left < right) {

                    // Use long to avoid integer overflow
                    sum = (long) n1 + n2 + nums[left] + nums[right];

                    if (sum == target) {

                        // Found a valid quadruplet
                        ans.add(Arrays.asList(
                            n1, n2, nums[left], nums[right]
                        ));

                        left++;
                        right--;

                        // Skip duplicate left values
                        while (left < right &&
                               nums[left] == nums[left - 1]) {
                            left++;
                        }

                    } 
                    else if (sum < target) {

                        // Need a larger sum
                        left++;

                    } 
                    else {

                        // Need a smaller sum
                        right--;
                    }
                }

                j++;
            }

            i++;
        }

        return ans;
    }
}
