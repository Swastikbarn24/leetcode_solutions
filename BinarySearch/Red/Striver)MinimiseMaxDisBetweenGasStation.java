/*
url : https://takeuforward.org/practice/dsa/minimise-max-distance-to-gas-stations

In this there are three approaches go through each one for better understanding
*/

/*
1. Brute Force Approach
Idea:
- Initially, calculate the distance between every pair of consecutive gas stations.
- Find the maximum distance.
- Try placing a new gas station in the largest gap.
- Repeat this process k times.
- Every time, divide the selected gap into one additional segment.
- Finally, return the maximum distance among all gaps.
Example:

arr = [1, 2, 3, 4, 5], k = 2

Initially, all gaps are 1.

If we have:

arr = [1, 2, 3, 4, 5]

We place two additional stations, but since all gaps are already equal, the maximum distance remains 1.
Complexity:
- Time Complexity: O(k * n)
- Space Complexity: O(n)
Here, n is the number of existing gas stations.
*/

// Brute Force Approach
public double minimiseMaxDistanceBrute(int[] arr, int k) {

    int n = arr.length;

    // Stores how many stations are inserted in each gap
    int[] stations = new int[n - 1];

    // Place k stations one by one
    for (int count = 1; count <= k; count++) {

        double maxDistance = -1;
        int maxIndex = -1;

        // Find the gap having the maximum current distance
        for (int i = 0; i < n - 1; i++) {

            double originalGap = arr[i + 1] - arr[i];

            // Current maximum segment length in this gap
            double currentDistance =
                    originalGap / (stations[i] + 1);

            if (currentDistance > maxDistance) {
                maxDistance = currentDistance;
                maxIndex = i;
            }
        }

        // Insert one station into the largest gap
        stations[maxIndex]++;
    }

    double answer = 0;

    // Calculate the final maximum distance
    for (int i = 0; i < n - 1; i++) {

        double gap = arr[i + 1] - arr[i];

        double currentDistance =
                gap / (stations[i] + 1);

        answer = Math.max(answer, currentDistance);
    }

    return answer;
}

/*
2. Better Approach (Priority Queue / Max Heap)
Idea:

Instead of checking every gap to find the maximum distance in every iteration, use a Max Heap.
- Initially, insert all gaps into a Max Heap.
- Each gap stores:
  - Original distance.
  - Number of stations inserted into that gap.
- Extract the gap having the maximum current segment length.
- Insert one additional station into that gap.
- Push the updated gap back into the heap.
- Repeat this process k times.
Example:

arr = [1, 2, 3, 4, 5], k = 2

All gaps are initially 1.

The Max Heap helps us efficiently select the gap with the largest current segment length.
Complexity:
- Time Complexity: O(n + klog n)
- Space Complexity: O(n)
*/

import java.util.PriorityQueue;

class GasStationBetter {

    public double minimiseMaxDistance(int[] arr, int k) {

        int n = arr.length;

        // Max Heap based on current segment distance
        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[0], a[0])
        );

        // Insert all gaps into the Max Heap
        // Each entry: [current maximum distance, original gap, stations]
        for (int i = 0; i < n - 1; i++) {

            double gap = arr[i + 1] - arr[i];

            pq.offer(new double[]{gap, gap, 0});
        }

        // Insert k additional gas stations
        for (int i = 0; i < k; i++) {

            // Get the gap having the maximum current distance
            double[] largestGap = pq.poll();

            double originalGap = largestGap[1];
            int stations = (int) largestGap[2];

            // Insert one more station in this gap
            stations++;

            // Calculate updated maximum segment distance
            double newDistance =
                    originalGap / (stations + 1);

            // Insert updated gap back into the heap
            pq.offer(new double[]{
                newDistance, originalGap, stations
            });
        }

        // Maximum distance after placing all stations
        return pq.peek()[0];
    }
}

/*
3. Best Approach (Binary Search on Answer)
Optimal approach
Idea:

Instead of actually placing gas stations, we binary search on the answer (maximum allowed distance).

We know:
- Minimum possible maximum distance is 0 (theoretical lower bound).
- Maximum possible distance is the largest existing gap.
For every mid, check whether we can make every gap smaller than or equal to mid using at most k additional stations.

How to calculate required stations?

Suppose the original gap is 10 and the maximum allowed distance is 3.

We need to divide the gap into segments:

10 / 3 = 3.33

Therefore, we need 4 segments, which means 3 additional stations.

Formula:
stationsRequired = Math.ceil(gap/mid)-1

Binary Search:
- If required stations are less than or equal to k, our maximum distance might be smaller. Move hi left.
- Otherwise, we need more stations than available. Move lo right.
- Continue until the difference between lo and hi is sufficiently small.
Complexity:
- Time Complexity: O(n * log(D/ε))
- Space Complexity: O(1)
Where:
- n = Number of existing gas stations.
- D = Maximum initial gap.
- ε = Required precision (1e-6).
*/

class GasStationOptimal {

    public double minimiseMaxDistance(int[] arr, int k) {

        double low = 0;

        // Find the maximum existing gap
        double high = 0;

        for (int i = 1; i < arr.length; i++) {

            int gap = arr[i] - arr[i - 1];

            high = Math.max(high, gap);
        }

        // Binary search on the possible maximum distance
        while (high - low >= 1e-6) {

            double mid = low + (high - low) / 2;

            // Check whether mid is achievable using at most k stations
            if (canPlaceStations(arr, mid, k)) {

                // Try to minimize the maximum distance further
                high = mid;

            } else {

                // Need more stations, so increase allowed distance
                low = mid;
            }
        }

        // High represents the minimum achievable distance
        return high;
    }

    private boolean canPlaceStations(
            int[] arr, double maxAllowedDistance, int k) {

        int requiredStations = 0;

        // Calculate required stations for every existing gap
        for (int i = 1; i < arr.length; i++) {

            double gap = arr[i] - arr[i - 1];

            // Number of additional stations needed in this gap
            requiredStations +=
                    (int) Math.ceil(gap / maxAllowedDistance) - 1;

            // No need to check further if limit is exceeded
            if (requiredStations > k) {
                return false;
            }
        }

        return true;
    }
}
