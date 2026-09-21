/*

url : https://leetcode.com/problems/two-sum/
label : Green
Brute force : choose a element and add with every element to find sum. 

better approach(applied when array is unsorted) : use hasmap to store the complement of each element and for new element check whether its complement exists or not

best approach (applied when array is sorted) : use two pointer add 1st and last element.if sum>target then right--,if sum<target then left++.

*/

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map=new HashMap<>();
        int ar[]=new int[2];
        for(int i=0;i<nums.length;i++)
        {
            int comp=target-nums[i];
            if(map.containsKey(nums[i]))
                {
                    ar[0]=i;
                    ar[1]=map.get(nums[i]);
                    break;
                }
                else
                    map.put(comp,i);
        }
        return ar;
    }
}
