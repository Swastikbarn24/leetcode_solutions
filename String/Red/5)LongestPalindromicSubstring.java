/*
url : https://leetcode.com/problems/longest-palindromic-substring/

Thinking Process

Palindrome symmetry: Every palindrome mirrors around its center.

Two center types: Odd-length strings have one center index center, while even-length strings have a center between center and center + 1.

Boundary recovery: When the while loop stops, left and right are out of match or out of bounds.

Length formula: Indices from left + 1 to right - 1 inclusive have length (right - 1) - (left + 1) + 1, which simplifies to right - left - 1.

Start index formula: For a palindrome of length maxLength centered near center, the left edge sits at center - (maxLength - 1) / 2.

Approach

Guard empty input: Return "" immediately if s has length 0.

Iterate centers: Loop center from 0 to n - 1.

Expand both ways: Call expandAroundCenter(s, center, center) and expandAroundCenter(s, center, center + 1).

Track best substring: Compare Math.max(oddLength, evenLength) against maxLength, updating maxLength and bestStart on improvement.

Extract answer: Return s.substring(bestStart, bestStart + maxLength).

Complexity Analysis

Time Complexity: O(n^2) in the worst case, such as "aaaaa", where expansion scans across nearly the whole string for each of the n centers.

Space Complexity: O(1) auxiliary space because only scalar index and length variables are used (s.substring creates the final output string).
*/

class Solution {
    public String longestPalindrome(String s) {
        // Handle empty input safely before indexing or slicing.
        if (s == null || s.length() == 0) {
            return "";
        }

        int bestStart = 0;
        int maxLength = 1;
        int n = s.length();

        for (int center = 0; center < n; center++) {
            // Check palindromes with a single center character (odd length).
            int oddLength = expandAroundCenter(s, center, center);

            // Check palindromes with a gap between two characters (even length).
            int evenLength = expandAroundCenter(s, center, center + 1);

            int currentMax = Math.max(oddLength, evenLength);

            // Update window start index when a strictly longer palindrome is found.
            if (currentMax > maxLength) {
                maxLength = currentMax;
                bestStart = center - (maxLength - 1) / 2;
            }
        }

        return s.substring(bestStart, bestStart + maxLength);
    }

    private int expandAroundCenter(String s, int left, int right) {
        int n = s.length();

        // Expand outward while pointers stay in bounds and characters match.
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        // Subtract 1 because left and right moved one step past the valid palindrome.
        return right - left - 1;
    }
}
