/*
url : https://leetcode.com/problems/next-permutation/
Label : Yellow

brute force : 1)find all permutation
              2)Sort
              3)Linear Search 
              4)Then find next

optimal soln : 1)find the pivot point means find that element where prev element is lesser than current.let that idx be i.
                2)no pivot then simply reverse the array
                3)now find the idx of element which is just greater than i-1 element in right side of i-1 and swap them
                4)As right side of the i-1 is still sorted in descending order,to make them smallest combination we need to reverse that particular area. therefore we got next permutation
                
*/
class Solution {

    public void nextPermutation(int[] nums) {

        int n = nums.length;

        // Find the pivot index.
        // We need the first position from the right where nums[i-1] < nums[i].
        int i = n - 1;
        while (i > 0) {
            if (nums[i] <= nums[i - 1])
                i--;
            else
                break;
        }

        // If no pivot exists, the array is in descending order.
        // Therefore, this is the largest permutation.
        // Reverse the whole array to get the smallest permutation.
        if (i == 0) {
            reverse(nums, i, n - 1);
        }
        else {

            // nums[i-1] is the pivot element.
            int temp = nums[i - 1];

            // Initially consider the first element of the suffix
            // as the smallest element greater than the pivot.
            int min = i;

            // Search the remaining suffix for an even smaller
            // element that is still greater than the pivot.
            int j = i + 1;
            while (j < n) {
                if (nums[j] <= nums[min] && nums[j] > temp)
                    min = j;

                j++;
            }

            // Swap the pivot with the smallest element
            // that is greater than the pivot.
            nums[i - 1] = nums[min];
            nums[min] = temp;

            // The suffix is in descending order.
            // Reverse it to make it ascending (minimum possible order).
            reverse(nums, i, n - 1);
        }
    }

    // Reverses the elements between index i and j.
    private void reverse(int nums[], int i, int j) {

        while (i < j) {

            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;

            i++;
            j--;
        }
    }
}
