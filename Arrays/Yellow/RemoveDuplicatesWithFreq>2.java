/*
url: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
Label : Yellow
*/
class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length<3)
        return nums.length;
        int i=2,j=2;
        while(j<nums.length)
        {
            if(nums[j]!=nums[i-2]) //i is idx to check for duplicates.see here checking with i-2 instead of j-2. same with no duplicate check with i-1 instead of j-1
                nums[i++]=nums[j];
            j++;
        }
        return i;
    }
}
