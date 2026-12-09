/*
url : https://leetcode.com/problems/valid-anagram/

Approach
Length pre-check: Return false immediately if s.length() != t.length(), since strings of different lengths cannot be anagrams.

Frequency array (int[26]): Map each lowercase English letter 'a'–'z' to index 0–25 using char - 'a'. Increment for s and decrement for t in a single pass.

Balance verification: Check freq; if every slot equals 0, both strings have identical character frequencies and return true. Otherwise return false.

Complexity
Time Complexity: O(n), where n is the length of s and t. One loop scans both strings (O(n)), and checking the fixed 26-element array takes O(1).

Space Complexity: O(1) auxiliary space because freq always holds 26 integers regardless of input size.
*/

class Solution {
    public boolean isAnagram(String s, String t) {
        // Anagrams must have the exact same number of characters
        if (s.length() != t.length()) {
            return false;
        }

        // Tracks net character frequency for 'a' (index 0) through 'z' (index 25)
        int[] freq = new int[26];

        // Add count for s and subtract count for t in one pass
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        // Any non-zero count means character frequencies do not match
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
