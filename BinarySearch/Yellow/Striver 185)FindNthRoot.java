/*
url : https://takeuforward.org/practice/dsa/find-nth-root-of-a-number
*/

class Solution {
    public int NthRoot(int N, int M) {
        int lo=1,hi=M,ans=-1;
        while(lo<=hi)
        {
            int mid=lo+(hi-lo)/2;
            long val=helper(M,N,mid);
            if(val==M)
                return mid;
            else if(val<M)
                lo=mid+1;
            else
                hi=mid-1;
        }
        return -1;
    }

    long helper(int M,int N,int n)
    {
        int c=0;
        long ans=1;
        while(c<N)
        {
            if(ans>M/n)//to prevent int overflow
                return M+1;
            ans*=n;
            c++;
        }
        return ans;
    }
}
