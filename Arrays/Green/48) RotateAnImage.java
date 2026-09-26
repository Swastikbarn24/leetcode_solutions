/*
url : https://leetcode.com/problems/rotate-image/
label : Green

In this we have to rotate the matrix by 90 degree.
Step 1 : Find transpose of the matrix
Step 2 : Reverse each row

Time Complexity : O(n^2)
*/

class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int i=0,j=n-1;
      //Findind Transpose
        while(i<(n-1))
        {
            j=i;
            while(j<n)
            {
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
                j++;
            }
            i++;
        }
        i=0;
      //Reversing each row
        while(i<n)
        {
            j=0;
            while(j<(n/2))
            {
                int temp=matrix[i][j];
                matrix[i][j]=matrix[i][n-j-1];
                matrix[i][n-j-1]=temp;
                j++;
            }
            i++;
        }
    }
}
