/*
url : https://takeuforward.org/practice/dsa/aggressive-cows?sidebar=0&tab=problem

Aggressive Cows — Binary Search on Answer
Approach
1. Sort the stall positions so we can place cows from left to right.
2. We need to maximize the minimum distance between any two cows.
3. Apply Binary Search on Answer, where mid represents the minimum distance we want to maintain.
4. Use Greedy to check whether we can place all k cows with at least mid distance:
   - Place the first cow at the first stall.
   - Place the next cow at the earliest available stall satisfying the distance condition.
   - If we can place all k cows, mid is a valid answer.
5. If valid, search for a larger distance; otherwise, search for a smaller distance.
Binary Search Pattern: Maximize the Minimum
- Search space: 1 to maxPosition - minPosition
- Condition: isValid(mid)
- If valid → ans = mid, lo = mid + 1
- If invalid → hi = mid - 1

Complexity Analysis
Let n = number of stalls and D = maximum possible distance.
- Sorting: \(O(n\log n)\)
- Binary Search: \(O(\log D)\)
- Greedy validation: \(O(n)\)
- Total Time: \(O(n\log n+n\log D)\)
- Auxiliary Space: \(O(1)\), excluding sorting space.
Pattern to Remember
Binary Search on Answer → Maximize the Minimum

When a problem asks to maximize the minimum value:
- Valid condition is generally monotonic.
- If mid is valid, try a larger value.
- If mid is invalid, try a smaller value.
The key is to identify a greedy function that checks whether a particular answer is feasible.
*/


class Solution {
    public int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);

        int n = nums.length;
        int lo = 1;
        int hi = nums[n - 1] - nums[0];

        int ans = 0;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (isValid(nums, mid, k)) {
                ans = mid;
                lo = mid + 1; // Try maximizing the minimum distance
            } else {
                hi = mid - 1; // Distance is too large
            }
        }

        return ans;
    }

    boolean isValid(int[] nums, int dis, int k) {
        int count = 1;
        int prevCow = nums[0];

        // Greedily place cows at the earliest valid stalls
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - prevCow >= dis) {
                count++;
                prevCow = nums[i];

                if (count == k)
                    return true;
            }
        }

        return false;
    }
}
