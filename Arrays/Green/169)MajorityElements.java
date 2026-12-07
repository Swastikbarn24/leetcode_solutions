/*
url : https://leetcode.com/problems/majority-element/
Label : Green

Used Boyer–Moore Majority Vote Algorithm to find the element with most frequency then verify it for majority
*/

// 1. Find candidate. this give element with max freq in the array
for (int num : nums) {
    if (c == 0) {
        ele = num;
        c = 1;
    } else if (num == ele) {
        c++;
    } else {
        c--;
    }
}

// // 2. Verify only if majority is NOT guaranteed
// c = 0;

// for (int num : nums) {
//     if (num == ele)
//         c++;
// }

// if (c > nums.length / 2)
//     return ele;

// return -1;
// the above code is ok but not need to verify bcoz the questions gurantees that there exists a majority element so we do:
return ele;
