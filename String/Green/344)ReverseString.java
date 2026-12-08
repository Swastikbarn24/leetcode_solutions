/*
url : https://leetcode.com/problems/reverse-string/description/
*/

class Solution {
    public void reverseString(char[] s) {
        int n=s.length;
      //swap ith index char with n-i-1 char.Do till half only as after that it will again reverse and generate initial string
        for(int i=0;i<n/2;i++)
        {
            char temp=s[i];
            s[i]=s[n-i-1];
            s[n-i-1]=temp;
        }
    }
}
