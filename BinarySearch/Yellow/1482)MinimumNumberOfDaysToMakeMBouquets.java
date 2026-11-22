/*
url : https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/description/

Pattern: Binary Search on Answer
How to think about this problem
1. Identify the actual question: We need the minimum number of days in which we can make m bouquets, each containing k adjacent flowers.

2. Think about what changes: The number of flowers bloomed changes with the number of days. We don't need to search for an element; we need to search for the minimum valid day.

3. Identify the search space:
- Minimum day = minimum value in bloomDay.
- Maximum day = maximum value in bloomDay.
4. Find monotonicity:
- If we can make m bouquets on day d, we can also make them on any later day.
- If we cannot make them on day d, we cannot make them on any earlier day.
Therefore, use binary search to find the first day for which the condition becomes true.

5. Write a helper function: For a given day, count consecutive bloomed flowers. Whenever the count reaches k, make one bouquet and reset the count.

Complexity Analysis
Complexity	Explanation
Time	O(n \log(max-min+1))
Space	O(1)

- Binary search takes O(log(max-min+1)) iterations.
- Each helper call traverses the array once: O(n).
- No extra space is used apart from variables.
*/


class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        // Not enough flowers to make m bouquets
        if(m > n / k)
            return -1;

        // Find the minimum and maximum possible days
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int day : bloomDay) {
            min = Math.min(min, day);
            max = Math.max(max, day);
        }

        // Search for the first day when demand becomes possible
        int lo = min, hi = max, minDays = max;

        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            // Check whether m bouquets can be made by this day
            boolean demandPossible = helper(bloomDay, m, k, mid);

            if(demandPossible) {
                minDays = mid;
                hi = mid - 1; // Try finding an earlier valid day
            }
            else {
                lo = mid + 1; // Need more days for flowers to bloom
            }
        }

        return minDays;
    }

    boolean helper(int bloomDay[], int m, int k, int day) {
        int c = 0, bouquet = 0;

        for(int i = 0; i < bloomDay.length; i++) {

            if(bloomDay[i] <= day)
                c++;       // Flower has bloomed
            else
                c = 0;     // Unbloomed flower breaks adjacency

            if(c == k) {
                bouquet++; // One bouquet completed
                c = 0;     // Start counting for the next bouquet
            }

            if(bouquet == m)
                return true;
        }

        return false;
    }
}
