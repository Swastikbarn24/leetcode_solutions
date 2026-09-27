/*
url : https://leetcode.com/problems/subarray-sum-equals-k/
label : yellow

Brute force : we calculate sum of each subarrays and then count=> O(n^3)

Approach — Prefix Sum + HashMap
Keep a running prefix sum sum.
For each element, calculate diff = sum - k.
If diff exists in the HashMap, its frequency tells us how many subarrays ending at the current index have sum k. Add that frequency to c.
Then store the current sum in the HashMap with its frequency.
Initialize map.put(0, 1) to handle subarrays starting from index 0.

Order: Check → Store, so only previous prefix sums are used for counting.

Complexity: O(n) time, O(n) space.
*/

class Solution {

    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int i = 0;
        int c = 0;
        int n = nums.length;

        // Prefix sum 0 exists once before the array starts
        map.put(0, 1);

        while (i < n) {

            // Current prefix sum
            sum += nums[i];

            // We need a previous prefix sum = sum - k
            int diff = sum - k;

            // Count how many times this previous prefix sum occurred
            c += map.getOrDefault(diff, 0);

            // Store current prefix sum for future elements
            map.put(sum, map.getOrDefault(sum, 0) + 1);

            i++;
        }

        return c;
    }
}
