/*
url : https://leetcode.com/problems/pascals-triangle/
label : Yellow

In this we will learn how to calculate nPr and nCr
*/

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> lst=new ArrayList<>();
        int i=0;
        while(i<numRows)
        {
            lst.add(nCr(i));
            i++;
        }
        return lst;
    }
    private List<Integer> nCr(int n)
    {
        List<Integer> lst=new ArrayList<>();
      //this loop is to change r every time
        for(int r=0;r<=n;r++)
        {
            int res=1;
            for(int i=1;i<=r;i++)
            {
                res=res*(n-r+i)/i;
            }
            lst.add(res);
        }
        return lst;
    }
}
