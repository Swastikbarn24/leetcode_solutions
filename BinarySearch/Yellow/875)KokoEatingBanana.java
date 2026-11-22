/*
url : https://leetcode.com/problems/koko-eating-bananas/

Approach: Binary Search on Answer
How to think:
- We need the minimum eating speed k, not an array element.
- Search space: [1, max(piles)].
- For any speed mid, calculate total hours required.
- If hours <= h, speed is valid. Store it and search left for a smaller speed.
- If hours > h, speed is insufficient. Search right.
Why Binary Search?

The condition is monotonic: increasing speed can only decrease or maintain the required hours. So valid speeds form a continuous range, and we need the first valid speed.
*/


class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = Integer.MIN_VALUE;

        // Find maximum pile: maximum possible eating speed.
        for (int pile : piles) {
            max = Math.max(pile, max);
        }

        int lo = 1, hi = max, ans = max;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            // Calculate hours required at speed mid.
            int val = helper(piles, mid);

            if (val <= h) {
                // Valid speed: store answer and search for a smaller speed.
                ans = mid;
                hi = mid - 1;
            } else {
                // Insufficient speed: increase the eating speed.
                lo = mid + 1;
            }
        }

        return ans;
    }

    int helper(int[] piles, int speed) {
        int timeTaken = 0;

        for (int pile : piles) {
            // Each pile requires ceil(pile / speed) hours.
            timeTaken += (pile + speed - 1) / speed;
        }

        return timeTaken;
    }
}
