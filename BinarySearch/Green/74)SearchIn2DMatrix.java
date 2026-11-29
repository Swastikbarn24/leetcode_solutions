/*
url : https://leetcode.com/problems/search-a-2d-matrix/

first searcg the row in which target can exist.
then search in that row

time complexity : log(m*n)
*/

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length;
        int col=matrix[0].length;
        int lRow=0,hRow=row-1,
        mRow=0,mCol=0,
        lCol=0,hCol=col-1;
        while(lRow<=hRow)
        {
            mRow=lRow+(hRow-lRow)/2;
            if(target>=matrix[mRow][0]&&target<=matrix[mRow][col-1])
                break;
            else if(target<matrix[mRow][0])
                hRow=mRow-1;
            else
                lRow=mRow+1;
        }
        //if no such row is found then return false
        if (lRow > hRow)
            return false;
        while(lCol<=hCol)
        {
            mCol=lCol+(hCol-lCol)/2;
            if(target==matrix[mRow][mCol])
                return true;
            else if(target<matrix[mRow][mCol])
                hCol=mCol-1;
            else
                lCol=mCol+1;
        }
        return false;
    }
}
