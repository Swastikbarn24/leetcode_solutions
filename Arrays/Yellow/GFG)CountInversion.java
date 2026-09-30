/*
url : https://www.geeksforgeeks.org/problems/inversion-of-array-1587115620/1

Approach
Use Merge Sort to count inversions efficiently.
During the merge of two already sorted halves:
- If ar[i] <= ar[j], there is no inversion, so place ar[i] in temp.
- If ar[i] > ar[j], then ar[j] is smaller than every remaining element from i to mid.
- Therefore, the number of new inversions is:
mid - i + 1

- Store the merged result in a temporary array and copy it back to the original array.
Time Complexity: O(n log n)
Space Complexity: O(n)
*/

class Solution {
    public int inversionCount(int arr[]) {
        return (int) mergeSort(arr, 0, arr.length - 1);
    }

    // Divide the array and count inversions in both halves
    // and during the merge
    public long mergeSort(int[] ar, int lo, int hi) {
        if (lo >= hi)
            return 0;

        int mid = lo + (hi - lo) / 2;

        long count = 0;

        count += mergeSort(ar, lo, mid);
        count += mergeSort(ar, mid + 1, hi);
        count += merge(ar, lo, mid, hi);

        return count;
    }

    // Merge two sorted halves and count cross inversions
    public long merge(int[] ar, int lo, int mid, int hi) {

        int[] temp = new int[hi - lo + 1];

        int i = lo, j = mid + 1, k = 0;
        long count = 0;

        while (i <= mid && j <= hi) {

            if (ar[i] <= ar[j]) {
                temp[k++] = ar[i++];
            } else {
                temp[k++] = ar[j++];

                // All remaining elements in the left half
                // are greater than ar[j - 1]
                count += mid - i + 1;
            }
        }

        // Copy remaining left-half elements
        while (i <= mid)
            temp[k++] = ar[i++];

        // Copy remaining right-half elements
        while (j <= hi)
            temp[k++] = ar[j++];

        // Copy sorted elements back to the original array
        for (int x = 0; x < temp.length; x++)
            ar[lo + x] = temp[x];

        return count;
    }
}
