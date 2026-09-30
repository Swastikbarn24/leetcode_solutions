/*
url : https://leetcode.com/problems/merge-sorted-array/

Approach

Since nums1 already has enough space to store all elements, we merge nums2 into nums1 from the end.

i points to the last valid element of nums1.

j points to the last element of nums2.

k points to the last position of nums1.

Compare nums1[i] and nums2[j] and place the larger element at nums1[k].

Move the corresponding pointer backward.

If elements of nums2 are left, copy them into nums1.

We don't need to copy the remaining elements of nums1 because they are already in their correct positions.

Time Complexity: O(m + n)
Space Complexity: O(1)

*/

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        // Start from the last valid elements and last position
        int i = m - 1;
        int j = n - 1;
        int k = nums1.length - 1;

        // Place the larger element at the end of nums1
        while (i >= 0 && j >= 0) {

            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }

            k--;
        }

        // Copy remaining elements of nums2
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }
}

