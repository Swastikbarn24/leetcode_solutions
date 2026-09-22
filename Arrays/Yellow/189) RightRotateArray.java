// url : https://leetcode.com/problems/rotate-array/

// Right rotate the array by k positions:
// 1) Reverse the whole array
// 2) Reverse the first k elements
// 3) Reverse the remaining n-k elements

// For left rotation by k positions:
// 1) Reverse the first k elements
// 2) Reverse the remaining n-k elements
// 3) Reverse the whole array

class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int left, int right) {

        while (left < right) {

            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}
