/*
url = https://leetcode.com/problems/3sum/
**Boye's Moore Algo
1. Sort the array.
2. Skip duplicate fixed 
3. Fix one element `nums[i]`.
4. Use two pointers:
   - `left = i + 1`
   - `right = n - 1`
5. If sum == 0 → store the triplet and move both pointers and then check duplicates left elements to avoid duplicate triplets..
6. If sum < 0 → increase `left` to increase the sum.
7. If sum > 0 → decrease `right` to decrease the sum.

Sorting       → O(n log n)
Two pointers  → O(n) for each fixed element
Fixed element → O(n)

Total         → O(n²)
Space         → O(1) excluding output
*/

// LeetCode 15 - 3Sum

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        // Sorting allows the two-pointer approach
        // and makes duplicate handling easier.
        Arrays.sort(nums);

        List<List<Integer>> lOut = new ArrayList<>();
        int n = nums.length;
        int i = 0;

        while (i < n - 2) {

            // Skip duplicate fixed elements
            // to avoid duplicate triplets.
            if (i != 0 && nums[i] == nums[i - 1]) {
                i++;
                continue;
            }

            int fixed = nums[i];

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = fixed + nums[left] + nums[right];

                if (sum == 0) {

                    // Found a valid triplet.
                    lOut.add(Arrays.asList(
                        fixed, nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    // Skip duplicate left elements.
                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                } else if (sum < 0) {

                    // Need a larger sum.
                    left++;

                } else {

                    // Need a smaller sum.
                    right--;
                }
            }

            // Move to the next fixed element.
            i++;
        }

        return lOut;
    }
}

