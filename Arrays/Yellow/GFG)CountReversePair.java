/*
url : https://www.geeksforgeeks.org/problems/count-reverse-pairs/1

Approach
- Use Merge Sort to divide the array into two halves recursively.
- Each half is sorted before processing the current merge.
- While merging two sorted halves, count cross reverse pairs satisfying:
  - i < j
  - arr[i] > 2 * arr[j]
- When arr[i] <= arr[j], simply add arr[i] to the temporary array.
- When arr[i] > arr[j]:
  - Add arr[j] to the temporary array.
  - Start from the end of the left half and check how many remaining elements satisfy arr[c] > 2 * arr[j].
  - Since the left half is sorted, stop as soon as arr[c] <= 2 * arr[j].
  - Increment the reverse-pair count for every qualifying element.
- After counting, complete the normal merge by copying the remaining elements.
- Copy the sorted temporary array back into the original array.
- Return the total count obtained from:
  - Left-half reverse pairs
  - Right-half reverse pairs
  - Cross-half reverse pairs
Time Complexity: O(n²) worst case for this implementation.
Space Complexity: O(n) for the temporary array.
*/

class Solution {

    public int countRevPairs(int[] arr) {
        return (int) mergeSort(arr, 0, arr.length - 1);
    }

    /*
     * Merge sort is used to divide the array into sorted halves.
     * Reverse pairs are counted while merging the two sorted halves.
     */
    public long mergeSort(int[] ar, int lo, int hi) {

        if (lo >= hi)
            return 0;

        int mid = lo + (hi - lo) / 2;

        long count = 0;

        // Count reverse pairs completely inside the left half.
        count += mergeSort(ar, lo, mid);

        // Count reverse pairs completely inside the right half.
        count += mergeSort(ar, mid + 1, hi);

        // Count reverse pairs crossing the two halves and merge them.
        count += merge(ar, lo, mid, hi);

        return count;
    }

    /*
     * Both halves are already sorted.
     *
     * While merging, whenever ar[i] > ar[j], ar[j] is smaller than
     * the current left element. We then check how many remaining
     * elements in the left half satisfy:
     *
     *                  ar[c] > 2 * ar[j]
     *
     * Since the left half is sorted, once an element does not satisfy
     * the condition, all elements before it will also fail.
     */
    public long merge(int[] ar, int lo, int mid, int hi) {

        int[] temp = new int[hi - lo + 1];

        int i = lo, j = mid + 1, k = 0;
        long count = 0;

        while (i <= mid && j <= hi) {

            if (ar[i] <= ar[j]) {
                temp[k++] = ar[i++];
            } 
            else {
                temp[k++] = ar[j++];

                // Count left elements satisfying ar[c] > 2 * ar[j - 1].
                int c = mid;
                int n = ar[j - 1];

                while (c >= i) {

                    if (ar[c] <= 2L * n)
                        break;

                    count++;
                    c--;
                }
            }
        }

        // Add remaining elements from the left half.
        while (i <= mid)
            temp[k++] = ar[i++];

        // Add remaining elements from the right half.
        while (j <= hi)
            temp[k++] = ar[j++];

        // Copy the sorted elements back into the original array.
        for (int x = 0; x < temp.length; x++)
            ar[lo + x] = temp[x];

        return count;
    }
}
