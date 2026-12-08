/*
url : https://leetcode.com/problems/length-of-last-word/
*/

class Solution {
    public int lengthOfLastWord(String s) {
      //remove leading and trailing spaces 
        s=s.trim();
        int len=s.length();
        int c=0;
      //after removing spaces and then len=0 then ans will be 0
        if(len==0)
            return c;
        int i=len-1;
      //do this until ' ' is found
        while(i>=0&&s.charAt(i)!=' ')
        {
            c++;
            i--;
        }
        return c;
    }
}
