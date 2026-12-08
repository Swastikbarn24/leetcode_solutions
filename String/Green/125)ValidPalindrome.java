/*
url : https://leetcode.com/problems/valid-palindrome/
*/

class Solution {
    public boolean isPalindrome(String s) {
        
        int len=s.length();
        int left=0,right=len-1;
        while(left<right)
        {
            char ch1=s.charAt(left);
            char ch2=s.charAt(right);
          //ignore non alphanumeric characters
            if(!Character.isLetterOrDigit(ch1))
            {
                left++;
                continue;
            }
          //ignore non alphanumeric characters
            if(!Character.isLetterOrDigit(ch2))
            {
                right--;
                continue;
            }
          //convert to lowercase and then compare
            if(Character.toLowerCase(ch1)!=Character.toLowerCase(ch2))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
