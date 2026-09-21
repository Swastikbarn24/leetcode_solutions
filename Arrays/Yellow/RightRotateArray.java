// problem link : https://leetcode.com/problems/rotate-array/

// in this right rotate question we have to reverse the array three times
// 1) reverese the whole array
// 2) reverse the first k elements of the array
// 3) reverse the rest(n-k) elements of the array

// if the ques is for rotating the array by k left position we have to reverse the array three times
// 1) reverese the whole array
// 2) reverse the last k elements of the array
// 3) reverse the rest(n-k) elements of the array

class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }
    private void reverse(int nums[],int left,int right)
    {
        while(left<right)
        {

        int temp=nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
        left++;
        right--;
        }
    }
}
