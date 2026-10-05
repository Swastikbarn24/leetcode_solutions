/*
url : https://www.geeksforgeeks.org/problems/count-reverse-pairs/1

Approach
- Use Merge Sort to divide the array into two sorted halves.
- Recursively count reverse pairs in:
  - Left half
  - Right half
  - Across the two halves
- While counting cross-half pairs, both halves are already sorted.
- For every element ar[i] in the left half, use a pointer j in the right half to find elements satisfying:
  ar[i] > 2 * ar[j].
- Since both halves are sorted, j only moves forward and is never reset.
- Therefore, counting cross pairs takes O(n) for each merge.
- Finally, perform the normal merge to keep the array sorted.
Complexity
- Time: O(n log n)
- Space: O(n)
*/

class Solution {

    public int countRevPairs(int[] arr) {
        return (int) mergeSort(arr, 0, arr.length - 1);
    }

    // Divide the array and count reverse pairs in each part.
    public long mergeSort(int[] ar, int lo, int hi) {

        if (lo >= hi)
            return 0;

        int mid = lo + (hi - lo) / 2;

        long count = 0;

        // Count reverse pairs in the left half.
        count += mergeSort(ar, lo, mid);

        // Count reverse pairs in the right half.
        count += mergeSort(ar, mid + 1, hi);

        // Count cross reverse pairs and merge both halves.
        count += merge(ar, lo, mid, hi);

        return count;
    }

    // Count cross reverse pairs and merge the two sorted halves.
    public long merge(int[] ar, int lo, int mid, int hi) {

        long count = 0;

        /*
         * Count pairs satisfying:
         * ar[i] > 2 * ar[j]
         *
         * Since both halves are sorted, j only moves forward.
         */
        int j = mid + 1;

        for (int i = lo; i <= mid; i++) {

            while (j <= hi && (long) ar[i] > 2L * ar[j]) {
                j++;
            }

            // All elements from mid + 1 to j - 1 form reverse pairs with ar[i].
            count += j - (mid + 1);
        }

        // Normal merge of the two sorted halves.
        int[] temp = new int[hi - lo + 1];

        int i = lo;
        j = mid + 1;
        int k = 0;

        while (i <= mid && j <= hi) {

            if (ar[i] <= ar[j]) {
                temp[k++] = ar[i++];
            } else {
                temp[k++] = ar[j++];
            }
        }

        // Copy remaining elements from the left half.
        while (i <= mid)
            temp[k++] = ar[i++];

        // Copy remaining elements from the right half.
        while (j <= hi)
            temp[k++] = ar[j++];

        // Copy the sorted result back to the original array.
        for (int x = 0; x < temp.length; x++)
            ar[lo + x] = temp[x];

        return count;
    }
}
