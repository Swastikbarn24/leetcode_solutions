/*
url : https://leetcode.com/problems/subarray-sum-equals-k/
label-yellow
// Approach:
// Use prefix sum + HashMap.
// If currentSum - k exists, a subarray with sum k ends here.
// Here frequency is not managed so that no duplicates sum will be there because we are having concern of first occurence of the sum as it can give longest subarray
//
// Time: O(n)
// Space: O(n)
if elements are non -ve then best technique is use sliding window remember that
img reference : https://github.com/Swastikbarn24/leetcode_solutions/blob/main/Pictures/WIN_20260920_16_54_23_Pro.jpg
if elements are non -ve then best technique is use sliding window remember that
*/

public static int subArraySum(int nums[], int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, i, maxSize = 0;
        for (i = 0; i < nums.length; i++) {
            sum += nums[i];
            int diff = sum - k;// diff here means as sum is sum till ith term,rem is idx till where sum=sum-k
//checking of diff is done first and then current sum is added to map => remember
            if (map.containsKey(diff)) {
                if (maxSize < i - map.get(diff)) {
                    maxSize = i - map.get(diff);
                }
            }
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }
        return maxSize;
    }
