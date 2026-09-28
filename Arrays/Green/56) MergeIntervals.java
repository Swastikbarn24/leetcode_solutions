/*
url : https://leetcode.com/problems/merge-intervals/
label : Green

Approach
Sort intervals by starting point.
Maintain idxCanMerge as the index of the last merged interval.
Start counter from the second interval.
If the current interval overlaps the last merged interval:
Extend its ending point using Math.max().
Otherwise, move idxCanMerge forward and place the current interval there.
Finally, return only the valid merged portion using Arrays.copyOfRange().

Complexity: O(n log n) time, O(1) extra space apart from sorting/output.
*/

class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;

        // Sort intervals by their starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int idxCanMerge = 0;
        int counter = 1;

        while (counter < n) {

            // Current interval overlaps with the last merged interval
            if (intervals[idxCanMerge][1] >= intervals[counter][0]) {
                intervals[idxCanMerge][1] =
                    Math.max(intervals[idxCanMerge][1], intervals[counter][1]);
            }

            // No overlap: move to the next position for a new merged interval
            else {
                intervals[++idxCanMerge] = intervals[counter];
            }

            counter++;
        }

        // Return only the merged intervals
        return Arrays.copyOfRange(intervals, 0, idxCanMerge + 1);
    }
}
