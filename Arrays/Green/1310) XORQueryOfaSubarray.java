/*
url : https://leetcode.com/problems/xor-queries-of-a-subarray/
label : Green
*/

class Solution { 
    public int[] xorQueries(int[] arr, int[][] queries) { 
 
        int n = arr.length; 
 
        int[] prefix = new int[n]; 
        
        prefix[0]=arr[0];
        
        // Build prefix XOR 
        for (int i = 1; i < n; i++) { 
            prefix[i] = prefix[i-1] ^ arr[i]; 
        } 
 
        int[] ans = new int[queries.length]; 
 
        int j = 0; 
 
        for (int[] query : queries) { 
 
            int left = query[0]; 
            int right = query[1]; 
 
            // XOR of arr[left...right] 
            ans[j++] = prefix[right ] ^ prefix[left]^arr[left]; 
        } 
 
        return ans; 
    } 
}
